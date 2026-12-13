# ADR 0002 – Habilidades especiais e controle por faixa de nível

Status: Aceita
Data: 2026-12-13
Autor principal: Bernardo Peccini de Andrade (202565009AC)
Revisor: 

## Contexto
Parte dos modelos possui habilidades especiais próprias: `Voador` (`voar()`, em `Falcao` e `FalcaoOrbital`), `Holografico` (`projetarHolograma()`, em `Holo`), `Submersivel` (`submergir()`, em `Nautilus`), `AutoReparavel` (`executarAutoReparo()`, em `Tita`) e `Autodidata` (`aprenderPorReforco()`, exclusiva do `FalcaoOrbital`). O `Sentinela` não possui nenhuma habilidade, enquanto o `FalcaoOrbital` acumula duas. Toda habilidade exige androide ativo (`Integridade > 0`), conta como atividade para passagem do tempo e `aprenderPorReforco()` só pode ocorrer uma vez por faixa de 10 níveis (`0–9`, `10–19`, `20–29`, ...).

## Decisão
Modelar as habilidades no pacote `habilidades` como cinco interfaces independentes e segregadas, todas declarando `throws AtividadeNaoPermitidaException`:
- `Voador.voar()`, `Holografico.projetarHolograma()`, `Submersivel.submergir()`, `AutoReparavel.executarAutoReparo()` e `Autodidata.aprenderPorReforco()`.
- Cada subclasse concreta implementa apenas as interfaces correspondentes ao seu modelo (`FalcaoOrbital` herda `Voador` de `Falcao` e implementa `Autodidata`; `Sentinela` não implementa nenhuma).
- Na execução de cada habilidade, o modelo verifica `verificaAtivo()` (lançando `AtividadeNaoPermitidaException` se desativado), aplica o bônus imediato via helpers de `Androide` (`alterarEstabilidade(10)`, `alterarLubrificacao(30)` ou `addExp(40)`) e chama `registrarAtividade()`.
- **Controle da regra "uma vez por faixa de 10 níveis":** `FalcaoOrbital` mantém o atributo privado `ultimaFaixaReforco` inicializado em `-1`. Ao chamar `aprenderPorReforco()`, calcula `int faixaAtual = getNivel() / 10`; se `faixaAtual == this.ultimaFaixaReforco`, lança `AtividadeNaoPermitidaException`; caso contrário, atualiza `this.ultimaFaixaReforco = faixaAtual` antes de somar `40` de experiência (que pode disparar `atualizarFirmware()`).

## Alternativas consideradas
- **Declarar os cinco métodos na classe `Androide`:** descartada por violar o Princípio da Segregação de Interfaces (ISP), forçando `Sentinela` e os demais modelos a herdar ou stubar métodos que não possuem.
- **Interface única `HabilidadeEspecial` com método genérico:** descartada porque o enunciado exige os cinco nomes específicos de interface e método, além de `FalcaoOrbital` possuir duas habilidades distintas.
- **Armazenar um `Set<Integer>` de faixas utilizadas em `FalcaoOrbital`:** descartada por ser redundante, já que o nível nunca diminui — um único `int` resolve em tempo e espaço constantes.

## Consequências
+ **Positivo:** Forte aderência ao ISP e ao OCP: cada modelo depende apenas das habilidades que possui e novas habilidades podem ser adicionadas sem alterar `Androide`.
+ **Positivo:** O uso de exceção checada impede consumo de tempo ou alterações de estado quando o androide está desativado ou já usou `aprenderPorReforco()` na faixa atual.
- **Negativo:** A camada de interface (`Oficina`) precisa identificar as interfaces implementadas pelo androide selecionado (e oferecer escolha no caso de `FalcaoOrbital`, que possui duas).

## Classes e pacotes afetados
`habilidades.Voador`, `habilidades.Holografico`, `habilidades.Submersivel`, `habilidades.AutoReparavel`, `habilidades.Autodidata`, `modelos.Falcao`, `modelos.FalcaoOrbital`, `modelos.Holo`, `modelos.Nautilus`, `modelos.Tita`, `excecoes.AtividadeNaoPermitidaException`
