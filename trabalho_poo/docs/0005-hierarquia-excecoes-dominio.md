# ADR 0005 Hierarquia de exceções de domínio
Status: aceito
Data: 2026-12-06
Autor principal: Pedro Henrique Gonçalves Borgerth (202565083AC)
Revisor: Nome do Colega (Matrícula do Colega)

## Contexto
O sistema exige que entradas inválidas (via console ou arquivos CSV), restrições de estado dos androides nas atividades, falta de insumos no almoxarifado e falhas de leitura/escrita em arquivos sejam tratadas sem encerrar abruptamente a execução. Além disso, cada integrante precisa ter uma forma padronizada de sinalizar e capturar erros de negócio sem acoplar as classes de modelo à interface de console.

## Decisão
Criar o pacote `excecoes` contendo quatro exceções checadas (herdando diretamente de `java.lang.Exception`), organizadas por domínio funcional para condensar grupos de falhas relacionadas:
- `AndroideInvalidoException`: validações de construção, duplicidade, frota vazia e seleção inválida.
- `AtividadeNaoPermitidaException`: pré-requisitos de integridade, bateria, lubrificação, restrições de recarga, competições e habilidades especiais.
- `AlmoxarifadoException`: ausência de unidades em estoque e incompatibilidade entre insumo e modelo de androide.
- `ArquivoOficinaException`: falhas de I/O, codificação UTF-8, cabeçalho inválido ou arquivos vazios nos CSVs de entrada e saída (com suporte a encadeamento via `Throwable`).

Condições previstas no fluxo normal (como exibir estatísticas com frota vazia, pular linhas em branco e ignorar registros duplicados durante a leitura de CSV) serão tratadas preventivamente com estruturas condicionais (`if/else`), sem lançar exceções.

## Alternativas consideradas
- **Exceções não checadas (`RuntimeException`):** descartada, pois o compilador não obrigaria o tratamento nos pontos de chamada, aumentando o risco de encerramento inesperado da JVM durante a avaliação.
- **Uma exceção específica para cada regra de negócio (ex.: `BateriaInsuficienteException`, `RecargaSeguidaException`):** descartada por gerar excesso de classes pequenas e poluir as assinaturas de métodos e blocos `catch` na interface de console.
- **Uso exclusivo de exceções padrão do Java (`IllegalArgumentException`, `IOException`):** descartada por misturar defeitos de programação ou falhas técnicas de baixo nível com regras de domínio da oficina.

## Consequências
+ **Positivo:** O compilador garante que todos os erros recuperáveis sejam tratados na camada de interface ou de importação, impedindo alterações parciais de estado ou avanço indevido de turno em ações recusadas.
+ **Positivo:** Separa claramente a lógica de validação (pacotes de modelo/serviço) da exibição de mensagens ao usuário (console), favorecendo o Princípio da Responsabilidade Única (SRP).
- **Negativo:** Exige a declaração explícita de `throws` nas assinaturas dos métodos intermediários até o ponto de captura.

## Classes e pacotes afetados
excecoes.AndroideInvalidoException, excecoes.AtividadeNaoPermitidaException, excecoes.AlmoxarifadoException, excecoes.ArquivoOficinaException (e as classes que os invocam nos pacotes de modelo, arquivo e menu principal)
