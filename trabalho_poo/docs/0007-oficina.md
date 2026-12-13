# ADR 0007 – Oficina como coordenadora central do sistema
Status: Aceito
Data: 2026-12-13
Autor principal: Peter William Borges e Silva (202535031)
Revisor: 

## Contexto
O sistema precisa permitir cadastrar e gerenciar androides de vários modelos, executar atividades com eles, controlar os insumos do almoxarifado, importar e exportar dados em CSV e apresentar estatísticas, tudo por um menu de console. É preciso definir quem mantém o estado da simulação e coordena essas operações.

## Decisão
A classe `oficina.Oficina` mantém o estado do sistema e coordena todas as operações.

### Estado
- `androidesCadastrados`: `HashSet<Androide>`, para não aceitar androides duplicados.
- `androideSelecionado`: alvo das atividades.
- `almoxarifado`: estoque de insumos.
- Contadores de androides criados, androides por modelo e tempo (a passagem do tempo é tratada em ADR própria).

### Inicialização
O construtor carrega `dados/estoque.csv` e depois `dados/androides.csv`. No carregamento de androides, linhas com menos de 8 campos são puladas sem aviso; modelos inválidos, números mal formados e duplicados geram uma mensagem e a carga continua.

### Cadastro e seleção
- Modelos aceitos: Falcão, Falcão Orbital, Holo, Sentinela, Nautilus e Titã.
- No cadastro manual, o nome não pode ser vazio e a idade não pode ser negativa. O androide começa com experiência 0, nível 0 e bateria, lubrificação e estabilidade 80.
- O primeiro androide cadastrado é selecionado automaticamente.
- Se o selecionado for removido, outro é escolhido; se não houver nenhum, a seleção fica vazia.

### Navegação
| Tela         | Método                | Função                                                            |
|--------------|-----------------------|-------------------------------------------------------------------|
| Inicial      | `telaInicial()`       | Leva ao sistema ou ao androide                                    |
| Sistema      | `telaSistema()`       | Cadastro, listagem, estatísticas, CSV e reposição do almoxarifado |
| Sem androide | `telaAndroideVazio()` | Oferece o cadastro                                                |
| Androide     | `telaAndroide()`      | Atividades, informações, remoção e troca de seleção               |

Os textos das telas ficam em `Telas`. A troca de tela é feita por chamadas entre os próprios métodos.

### Habilidades especiais
`usarHabilidadeEspecial()` identifica a habilidade do androide selecionado com `instanceof` sobre as interfaces de `habilidades`. Um androide que é `Voador` e `Autodidata` pode escolher qual usar.

### Persistência e estatísticas
A leitura de CSV é delegada a `LeitorCSV` e a escrita a `SaidaArquivosCSV`. A exportação é manual, pelo menu; sair do programa não grava os dados automaticamente por meio da `Oficina`.

## Alternativas consideradas

| Alternativa                                                                  | Motivo do descarte                                                                                                         |
|------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------|
| Separar em menu, repositório de androides, fábrica e serviço de estatísticas | Divide melhor as responsabilidades, mas exige mais classes e coordenação. É a refatoração recomendada se o sistema crescer |
| `ArrayList` para os androides                                                | Mantém a ordem, mas exigiria verificar duplicados manualmente                                                              |
| Laços (`while`) para a navegação                                             | Evitaria o crescimento da pilha; não há vantagem em manter a recursão, e a troca é recomendada                             |

## Consequências

### O que melhora
- O estado fica em um só lugar e o fluxo é fácil de acompanhar.
- Erros de cadastro e de CSV tratados com exceções não interrompem o programa.
- Os comportamentos específicos de cada modelo ficam fora do menu principal, exceto a escolha da habilidade.

### O que piora
- `Oficina` acumula muitas responsabilidades e é difícil de testar, pois mistura regras com leitura e escrita no console.
- A navegação recursiva faz a pilha crescer a cada troca de tela.
- Um novo `Scanner` sobre `System.in` é criado em vários métodos, o que pode perder entradas já armazenadas em buffer.
- A criação de androides se repete em três métodos; um novo modelo exige alterar todos, além da contagem por modelo.

### Problemas conhecidos
1. **Falha com `NullPointerException`:** em `telaAndroideVazio()`, se o cadastro falhar, o código ainda chama `androideSelecionado.getNome()`, que é nulo.
2. **Empate de nível:** a tela de estatísticas escolhe o último androide empatado (`>=`, `<=`) e o CSV escolhe o primeiro (`>`, `<`).
3. **Sobrecarga com oito parâmetros de `cadastrarAndroide`:** não é chamada em `Oficina` e conta um androide como criado mesmo se for duplicado.
4. **Estoque incompleto:** uma linha de `estoque.csv` sem a quantidade pode lançar `ArrayIndexOutOfBoundsException`, que não é tratada, caso `LeitorCSV` não a filtre.


## Classes e pacotes afetados

| Pacote             | Classes e interfaces                                                                                       |
|--------------------|------------------------------------------------------------------------------------------------------------|
| `oficina`          | `Oficina`, `Telas`                                                                                         |
| `modelos`          | `Androide`, `Falcao`, `FalcaoOrbital`, `Holo`, `Sentinela`, `Nautilus`, `Tita`                             |
| `habilidades`      | `Voador`, `Autodidata`, `Holografico`, `Submersivel`, `AutoReparavel`                                      |
| `almoxarifado`     | `Almoxarifado`, `Insumos`                                                                                  |
| `entradaesaidacsv` | `LeitorCSV`, `SaidaArquivosCSV`                                                                            |
| `excecoes`         | `AndroideInvalidoException`, `AlmoxarifadoException`, `ArquivoException`, `AtividadeNaoPermitidaException` |
