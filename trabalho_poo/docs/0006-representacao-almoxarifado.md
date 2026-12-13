# ADR 0006 – Representação do almoxarifado e compatibilidade de insumos

Status: Aceita
Data: 2026-12-13
Autor principal: Bernardo Peccini de Andrade (202565009AC)
Revisor:

## Contexto
A oficina gerencia sete tipos fixos de insumos carregados inicialmente de `dados/estoque.csv`, cada qual com um ganho específico de lubrificação (`+20`, `+35` ou `+50`) e compatível apenas com modelos determinados. A cada lubrificação bem-sucedida, uma unidade deve ser descontada do estoque; além disso, a regra de compatibilidade **não é herdada** (por exemplo, `FalcaoOrbital` não pode usar `OLEO_SINTETICO`, embora herde de `Falcao`). O sistema também exige uma ação de reposição que soma `5` unidades a todo insumo com menos de `3` unidades.

## Decisão
Separar o catálogo imutável de insumos do controle mutável de quantidades no pacote `almoxarifado`:
- **`almoxarifado.Insumos` (`enum`):** define as sete constantes exatamente com os códigos do CSV (`OLEO_SINTETICO`, `OLEO_AVIACAO`, `LUBRIFICANTE_GRAFITE`, `OLEO_SILICONE`, `GRAXA_LITIO`, `GRAXA_ALTA_PRESSAO`, `KIT_MANUTENCAO`), guardando `descricao`, `ganhoLubrificacao` e um `Set<String> modelosCompativeis` imutável (`Set.of`). Expõe `ehCompativelCom(String codigoModelo)` (comparação exata sem herança) e `fromCodigo(String)` (que lança `AlmoxarifadoException` para códigos inválidos).
- **`almoxarifado.Almoxarifado`:** encapsula um `EnumMap<Insumos, Integer>` privado inicializado com zero para todos os insumos. Expõe `definirQuantidade(Insumos, int)` (usado pela carga de CSV), `retirar(Insumos)`, `retirarParaModelo(Insumos, String codigoModelo)` (valida compatibilidade antes de descontar), `repor()` (`< 3 -> +5`), `getQuantidade(Insumos)`, `possuiDisponivel(Insumos)`, `getEstoque()` (cópia via `Collections.unmodifiableMap`) e `gerarResumoEstoque()`.
- **Integração com `modelos` e `oficina`:** `Androide.verLubrificar(Insumos, Almoxarifado)` passa `getCodigoModelo()` ao almoxarifado e trata `AlmoxarifadoException`, enquanto `Oficina` carrega `dados/estoque.csv` na inicialização e aciona a reposição sem avançar o tempo.

## Alternativas consideradas
- **Classe `Insumo` mutável com atributo `quantidade` em um `ArrayList`:** descartada por permitir duplicidade de registros, exigir busca linear e misturar catálogo fixo com estado de estoque.
- **Checar compatibilidade usando `instanceof` nas subclasses de `Androide`:** descartada porque `FalcaoOrbital instanceof Falcao` retorna `true`, violando a regra de compatibilidade não herdada.
- **Expor diretamente a referência do `Map` em `getEstoque()`:** descartada por quebrar o encapsulamento e permitir alterações externas sem validação de quantidade negativa.

## Consequências
+ **Positivo:** Encapsulamento rigoroso (apenas `Almoxarifado` altera o estoque) e separação de responsabilidades (SRP): `Almoxarifado` não depende de I/O de CSV nem das subclasses de `Androide`.
+ **Positivo:** Atomicidade na recusa: se o modelo for incompatível, `retirarParaModelo` lança `AlmoxarifadoException` sem descontar o insumo do estoque.
- **Negativo:** Os códigos em `modelosCompativeis` são `String`s que exigem consistência manual com o retorno de `getCodigoModelo()` em cada subclasse.

## Classes e pacotes afetados
`almoxarifado.Insumos`, `almoxarifado.Almoxarifado`, `excecoes.AlmoxarifadoException`, `modelos.Androide`, `oficina.Oficina`
