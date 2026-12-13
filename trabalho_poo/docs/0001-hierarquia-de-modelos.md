# ADR 0001 – Hierarquia de modelos de androides

Status: Aceita
Data: 2026-12-13
Autor principal: Bernardo Peccini de Andrade (202565009AC)
Revisor:

## Contexto
O sistema exige que nenhum androide pertença diretamente à categoria genérica `Androide`, devendo obrigatoriamente ser de um dos seis modelos (`Falcao`, `Holo`, `Sentinela`, `Nautilus`, `Tita` e `FalcaoOrbital`). Cada modelo possui valores próprios para treino, mapeamento, diagnóstico, recarga, competição, atualização de firmware e desgaste de turno. Além disso, o `FalcaoOrbital` deve reaproveitar integralmente os valores e a habilidade de voo do `Falcao`, mas possui habilidade adicional (`Autodidata`) e compatibilidade própria de insumos que não é herdada.

## Decisão
Estruturar o pacote `modelos` com a classe abstrata `Androide` na raiz da hierarquia e seis subclasses concretas:
- **`modelos.Androide` (abstrata):** concentra os atributos privados comuns, o cálculo de integridade (`atualizaIntegridade()`), os métodos públicos de validação (`verificaTreinar()`, `verificaMapear()`, `verificaDiagnostico()`, `verificaRecarregar()`, `verDisputaRob()`, `verLubrificar(...)`), a progressão de nível (`addExp(int)`) e os helpers encapsulados `protected` (`alterarBateria(int)`, `alterarLubrificacao(int)`, `alterarEstabilidade(int)`, `registrarAtividade()`), que garantem limites `[0, 99]` e recálculo de estado.
- **Cinco modelos diretos (`Falcao`, `Holo`, `Sentinela`, `Nautilus`, `Tita`):** estendem `Androide` e sobrescrevem os métodos `protected` específicos de cada atividade (`treinarNoCircuito`, `mapearSetor`, `executarDiagnostico`, `recarregar`, `disputarCompRobotica`, `atualizarFirmware`), além de `danificarAndroide()` e `getCodigoModelo()`.
- **Reaproveitamento em `FalcaoOrbital`:** faz `extends Falcao`, herdando automaticamente todos os 7 métodos de tabelas e `voar()`, sobrescrevendo apenas `getCodigoModelo()` (retornando `"FALCAO_ORBITAL"`) e implementando `Autodidata`.

## Alternativas consideradas
- **`FalcaoOrbital` estender `Androide` diretamente:** descartada por duplicar todas as tabelas de consumo/ganho e o método `voar()` já definidos em `Falcao`.
- **Atributos `protected` em `Androide` sem helpers `alterar...()`:** descartada por violar encapsulamento e obrigar cada modelo a repetir manualmente a trava `[0, 99]` e o recálculo da integridade.
- **Dezenas de getters numéricos abstratos (`getCustoBateriaTreino()`, etc.) por modelo:** descartada por tornar cada subclasse excessivamente verbosa frente ao modelo de ganchos por atividade já adotado em `Androide`.

## Consequências
+ **Positivo:** Elimina duplicação de lógica comum e favorece SRP (regras de validação e limites ficam em `Androide`) e OCP (novos modelos apenas estendem `Androide`).
+ **Positivo:** Polimorfismo direto na `Oficina`, que manipula qualquer instância via referência `Androide`.
- **Negativo / Atenção:** Como `FalcaoOrbital` é um `Falcao`, checagens com `instanceof Falcao` (como na contagem por modelo e compatibilidade) exigem tratar `FalcaoOrbital` antes ou usar `getCodigoModelo()` para preservar a correção semântica.

## Classes e pacotes afetados
`modelos.Androide`, `modelos.Falcao`, `modelos.FalcaoOrbital`, `modelos.Holo`, `modelos.Nautilus`, `modelos.Sentinela`, `modelos.Tita`
