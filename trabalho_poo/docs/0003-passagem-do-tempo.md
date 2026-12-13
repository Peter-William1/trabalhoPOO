# ADR 0003 – Passagem do tempo centralizada na Oficina
Status: Aceito
Data: 2026-12-12
Autor principal: Peter William Borges e Silva (202535031)
Revisor: 

## Contexto
O Sistema avança em unidades de tempo, agrupadas em turnos, e os androides ativos sofrem desgaste com o passar dos turnos. É preciso definir:

1. quem conta as unidades de tempo;
2. quando e como o desgaste é aplicado;
3. como impedir que a operação Atualizar Firmware seja chamada diretamente.

## Decisão

### Contagem do tempo
A classe `oficina.Oficina` é a única responsável pelo relógio da simulação, com três contadores privados:

| Atributo | Significado |
|---|---|
| `unitempo` | Unidades decorridas no turno atual (0 a 4) |
| `turno` | Número de turnos completos |
| `qntdunitemp` | Total acumulado de unidades de tempo |

O método `passarTempo()` incrementa `unitempo` e `qntdunitemp`. Quando `unitempo` chega a 5, ele é zerado e `turno` é incrementado.

### O que consome tempo
Cada ação abaixo consome 1 unidade, somente quando é realizada:

| Ação | Como o sucesso é verificado |
|---|---|
| Treinar, Mapear, Diagnóstico | `verificaTreinar()`, `verificaMapear()`, `verificaDiagnostico()` retornam `true` |
| Lubrificar | `verLubrificar(insumo, almoxarifado)` retorna `true` |
| Recarregar | `verificaRecarregar()` retorna `true` |
| Disputa | `verDisputaRob()` retorna `true` |
| Habilidade especial | O método da interface termina sem lançar `AtividadeNaoPermitidaException` |

Cadastrar, listar, selecionar, remover, consultar informações, gerar estatísticas, lidar com CSV e repor o almoxarifado não consomem tempo.

### Aplicação do desgaste
Ao fechar um turno, `passarTempo()` percorre `androidesCadastrados` e chama `danificarAndroide()` em cada androide para o qual `verificaAtivo()` retorna `true`. O desgaste atinge todos os ativos, não apenas o selecionado. `Oficina` decide **quando** desgastar; o androide decide **como**.

### Atualizar Firmware
`Oficina` não oferece opção de menu para Atualizar Firmware e não chama essa operação. Para que a restrição seja garantida pelo compilador, a operação deve ser declarada em `modelos.Androide` como `private` e acionada apenas por um método da própria classe, quando a regra do enunciado for satisfeita.

> **A confirmar:** `Androide.java` não foi analisado. A visibilidade do método, o ponto que o aciona e a condição de disparo precisam ser conferidos no código. A ausência da chamada em `Oficina` não impede, sozinha, que outra classe o chame.

## Alternativas consideradas

| Alternativa                                          | Motivo do descarte                                                                                                                                      |
|------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------|
| Cada `Androide` contar o próprio tempo               | O turno é da oficina inteira; contadores individuais poderiam divergir, e um androide parado não se desgastaria sem controle externo                    |
| Relógio em tempo real (`Timer` ou `Thread`)          | O tempo da simulação depende das ações do usuário; haveria concorrência com a leitura do console sem necessidade                                        |
| Classe separada (`Relogio`) com observadores         | Melhora a separação de responsabilidades, mas acrescenta estrutura para um único consumidor do evento de turno. É a evolução natural se surgirem outros |
| Atualizar Firmware público, controlado por convenção | Depende de disciplina; qualquer classe poderia chamá-lo                                                                                                 |

## Consequências

### O que melhora
- A regra de 5 unidades por turno e o desgaste estão em um único método.
- Ações que falham não gastam tempo.
- Um novo modelo de androide participa do desgaste sem alterar `passarTempo()`.

### O que piora
- Toda ação nova precisa lembrar de chamar `passarTempo()`; o compilador não cobra isso.
- `passarTempo()` é `public`, embora em `Oficina` só seja usado internamente. Recomenda-se torná-lo `private`, após confirmar que nenhuma outra classe o chama.
- O valor 5 está fixo no código; uma constante `UNIDADES_POR_TURNO` deixaria a regra explícita.
- `exportarEstatisticasCSV()` grava `unitempo` (0 a 4) em `TURNO_TEMPO_UTILIZADO`, enquanto a tela de estatísticas mostra `qntdunitemp` (total). Se o campo exportado deve ser o total, há um erro.
- O desgaste altera objetos guardados em um `HashSet`. Se `hashCode()` ou `equals()` usarem atributos que mudam, a remoção e a detecção de duplicados podem falhar (conferir em `Androide`).

### Impacto nos princípios SOLID

| Princípio | Impacto                                                                                                                                                       |
|-----------|---------------------------------------------------------------------------------------------------------------------------------------------------------------|
| SRP       | Prejudicado: `Oficina` cuida de menus, cadastro, CSV, estatísticas e tempo                                                                                    |
| OCP       | Favorecido no desgaste (chamada polimórfica ou herdada); prejudicado em `usarHabilidadeEspecial()`, cuja cadeia de `instanceof` cresce a cada nova habilidade |
| LSP       | Exige que toda subclasse aceite `danificarAndroide()` sem mudar o contrato esperado                                                                           |
| ISP       | Favorecido: habilidades separadas em interfaces específicas                                                                                                   |
| DIP       | Pouco atendido: `Oficina` cria e usa classes concretas diretamente                                                                                            |

## Classes e pacotes afetados

| Pacote             | Classes e interfaces                                                           | Papel                                            |
|--------------------|--------------------------------------------------------------------------------|--------------------------------------------------|
| `oficina`          | `Oficina`                                                                      | Conta o tempo e dispara o desgaste               |
| `modelos`          | `Androide`, `Falcao`, `FalcaoOrbital`, `Holo`, `Sentinela`, `Nautilus`, `Tita` | Executam ações e sofrem desgaste                 |
| `habilidades`      | `Voador`, `Autodidata`, `Holografico`, `Submersivel`, `AutoReparavel`          | Habilidades que consomem tempo                   |
| `excecoes`         | `AtividadeNaoPermitidaException`                                               | Impede o consumo de tempo em habilidade recusada |
| `almoxarifado`     | `Almoxarifado`, `Insumos`                                                      | Usados na lubrificação                           |
| `entradaesaidacsv` | `SaidaArquivosCSV`                                                             | Exporta os dados de turno e tempo                |