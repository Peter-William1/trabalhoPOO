# ADR 0004 – Leitura nativa, normalização e tratamento de erros em arquivos CSV
Status: Aceita
Data: 2026-12-10
Autor principal: Pedro Henrique Gonçalves Borgerth (202565083AC)
Revisor: Nome do Colega (MATRICULA_REVISOR)

## Contexto
O sistema necessita importar registros de modelos e insumos a partir de arquivos `.csv` delimitados por ponto e vírgula (`;`) contendo exatamente 8 colunas (`modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade`).

Conforme as regras do projeto, a leitura deve ser feita utilizando apenas recursos nativos da linguagem Java (sem bibliotecas externas como OpenCSV ou Apache Commons CSV). Além disso, os arquivos de entrada podem apresentar inconsistências como linhas em branco, colunas faltantes, espaços extras nas extremidades ou no meio dos textos, variações entre maiúsculas e minúsculas, códigos de modelo/insumo inexistentes e valores numéricos fora das faixas permitidas. O sistema não deve interromper toda a importação quando encontrar uma linha inválida; ele deve avisar sobre o erro e continuar processando o restante do arquivo.

## Decisão
Implementar a leitura e a validação de arquivos CSV na classe `LeitorCSV` (pacote `entradaesaidacsv`) combinada com a exceção personalizada `ArquivoException` (pacote `excecoes`), adotando as seguintes estratégias:

1. **Leitura nativa via API `java.io`:** Utilização de `BufferedReader` encapsulando um `FileReader` dentro de um bloco *try-with-resources* no método `lerArquivo(String arquivoCSV)`. O fluxo ignora a primeira linha (cabeçalho) por meio de uma flag booleana (`primeiraLinha`) e descarta linhas vazias com `linha.isBlank()`.
2. **Separação e normalização sem dependências externas:** Uso de `linha.split(";", -1)` (o parâmetro `-1` preserva campos vazios no final da linha para não mascarar erros de contagem de colunas). Em seguida, cada célula é padronizada individualmente com `.trim().toUpperCase().replaceAll("\\s+", "_")`, eliminando espaços nas pontas e substituindo múltiplos espaços internos por sublinhado (`_`).
3. **Validação em camadas e isolamento de falhas (`validarLinha`):**
   * **Estrutura:** Verifica se `colunas.length == 8`.
   * **Catálogo (coluna 0):** Confere se o código pertence às listas constantes `modelosValidos` ou `insumosValidos`.
   * **Identificação (coluna 1):** Trata a coluna `nome` apenas como texto não vazio, isolando-a do laço numérico.
   * **Regras numéricas (colunas 2 a 7):** Converte os valores com `Integer.parseInt()`, lançando `ArquivoException` para formatos não numéricos (`NumberFormatException`), valores negativos (`< 0`) ou valores `>= 100` (com exceção da coluna de índice `2`, referente à `idade`, que não possui teto máximo).
   * **Resiliência:** Cada chamada a `validarLinha` ocorre dentro de um `try-catch(ArquivoException e)` interno ao laço `while`, exibindo a mensagem de erro em `System.err` e prosseguindo para a próxima linha sem abortar o método.
4. **Escopo do leitor (não genérico):** Optou-se por um leitor especializado no domínio do problema em vez de um leitor genérico (`LeitorCSV<T>`), dado que as regras de validação de negócio (exceção do teto numérico apenas na coluna de idade e listas fechadas de modelos/insumos) são fortemente acopladas ao layout específico de 8 colunas do enunciado.

## Alternativas consideradas
* **Leitor genérico reutilizável (`LeitorCSV<T>` com interface `MapeadorLinha<T>`):** Avaliada para permitir a leitura de múltiplos formatos de CSV. Foi descartada nesta etapa porque o sistema possui um único layout rígido de importação com validações específicas por índice de coluna; criar uma abstração genérica adicionaria complexidade desnecessária.
* **Interromper a execução na primeira linha inválida (Fail-Fast):** Descartada porque invalidaria lotes inteiros de registros corretos por causa de um único erro pontual de digitação no arquivo.

## Consequências
* **O que melhora:** Zero dependências externas; baixo consumo de memória (leitura *streaming* linha a linha); alta tolerância a falhas de formatação humana (espaços extras e caixa baixa/alta); relatórios claros apontando o arquivo, o número exato da linha ignorada e o motivo do erro.
* **O que piora:** A classe `LeitorCSV` concentra regras fixas de negócio (listas `hardcoded` e índices de colunas). Caso surja um segundo formato de arquivo CSV no sistema, não será possível reutilizar a classe diretamente sem refatoração.
* **Impacto nos princípios SOLID:**
  * **SRP (Single Responsibility Principle):** Parcialmente atendido ao separar o tratamento de exceção (`ArquivoException`) da leitura, embora `LeitorCSV` acumule tanto o I/O do arquivo quanto as regras de validação de domínio.
  * **OCP (Open/Closed Principle):** Impactado negativamente pela ausência de um leitor genérico; adicionar novos modelos, insumos ou tipos de validação exige modificar diretamente o código-fonte de `LeitorCSV`.

## Classes e pacotes afetados
* `entradaesaidacsv.LeitorCSV` — Classe principal responsável pela leitura via `BufferedReader`, normalização das strings e validação estrutural e numérica das linhas.
* `excecoes.ArquivoException` — Exceção verificada (*checked exception*) customizada para encapsular o caminho do arquivo, a linha com erro e a causa da falha.
