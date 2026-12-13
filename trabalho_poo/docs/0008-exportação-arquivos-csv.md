# ADR 0008 – Estratégia de exportação e nomenclatura de arquivos CSV
Status: Aceita
Data: 2026-12-13
Autor principal: Pedro Henrique Gonçalves Borgerth (202565083AC)
Revisor: Nome do Revisor (Matrícula)

## Contexto
O sistema precisa exportar a lista de androides cadastrados e os indicadores estatísticos da simulação para arquivos CSV legíveis por planilhas (UTF-8 e separador `;`). Além disso, múltiplas exportações realizadas em sequência — inclusive dentro do mesmo segundo — não podem sobrescrever os arquivos gerados anteriormente, e erros de disco precisam ser tratados de forma padronizada pela aplicação.

## Decisão
A exportação é centralizada na classe utilitária `SaidaArquivosCSV`, no pacote `entradaesaidacsv`, utilizando am`java.nio.file` e métodos estáticos sobrecarregados (`exportarCSV(Set<Androide>)` e `exportarCSV(Map<String, String>)`). Os arquivos são salvos na pasta relativa `saida/` com nome no padrão `<prefixo>_yyyyMMdd_HHmmss.csv`. O método auxiliar privado `calculaCaminhoArquivo` verifica a existência do arquivo e adiciona um sufixo incremental (`_2`, `_3`, ...) em caso de colisão no mesmo segundo. Falhas de `IOException` são capturadas e relançadas como `ArquivoException`.

## Alternativas consideradas
- Sobrescrever um arquivo fixo (`androides.csv` e `estatisticas.csv`): descartada, pois causaria perda do histórico de simulações anteriores.
- Usar apenas o nome sem contador incremental: descartada, pois chamadas automatizadas ou testes rápidos executados no mesmo segundo sobrescreveriam o arquivo anterior.
- Usar `FileWriter` padrão sem especificar charset: descartada por depender da codificação padrão do sistema operacional, podendo corromper acentos em ambientes diferentes.

## Consequências
+ **SRP (Single Responsibility Principle):** `SaidaArquivosCSV` cuida exclusivamente da criação de diretório, resolução de nomes e escrita em disco, enquanto a serialização dos atributos permanece encapsulada em `Androide.paraCSV()`.
+ Garante preservação total do histórico de exportações e compatibilidade de caracteres (`UTF-8`) e colunas (`;`) com planilhas em português.
+ Encapsula erros técnicos de I/O na exceção de domínio `ArquivoException`, facilitando o tratamento na interface com o usuário.
- O uso de métodos `static` e do caminho fixo `Path.of("saida")` dificulta a injeção de dependência e o isolamento de diretórios durante testes unitários automatizados (acoplamento rígido ao sistema de arquivos).
- A concatenação manual com `"/"` em `PASTA_SAIDA + "/"` depende do separador de caminho em vez de `PASTA_SAIDA.resolve(...)`.

## Classes e pacotes afetados
entradaesaidacsv.SaidaArquivosCSV, modelos.Androide, excecoes.ArquivoException
