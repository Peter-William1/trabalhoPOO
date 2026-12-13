package oficina;

import excecoes.AndroideInvalidoException;
import modelos.*;

import java.util.*;

import almoxarifado.Almoxarifado;
import almoxarifado.Insumos;
import entradaesaidacsv.LeitorCSV;
import entradaesaidacsv.SaidaArquivosCSV;
import excecoes.AlmoxarifadoException;
import excecoes.ArquivoException;
import excecoes.AtividadeNaoPermitidaException;
import habilidades.*;

/**
 * Classe controladora e fachada principal da aplicação de simulação da oficina
 * de androides. Coordena o fluxo de navegação pelos menus interativos de console,
 * o ciclo de vida e cadastro dos diferentes modelos de androides (via entrada
 * manual, parâmetros ou importação de arquivos CSV), o controle de passagem de
 * unidades de tempo e turnos com desgaste periódico dos equipamentos ativos,
 * o gerenciamento e reposição de insumos do almoxarifado, a execução de ações,
 * manutenções e habilidades especiais polimórficas do androide selecionado,
 * além da apuração e exportação de estatísticas gerais do sistema.
 *
 * @author Peter William Borges e Silva
 */
public class Oficina {
    private int unitempo;
    private int turno;
    private HashSet<Androide> androidesCadastrados;
    private int qntdcriados;
    private Map<String, Integer> qntdmodelo;
    private int qntdunitemp;
    private Androide androideSelecionado;
    private Almoxarifado almoxarifado;

    public Oficina(){
        this.unitempo =0;
        this.turno = 0;
        this.androidesCadastrados = new HashSet<>();
        this.qntdcriados = 0;
        this.qntdmodelo = new HashMap<>();
        this.qntdmodelo.put("Falcao",0);
        this.qntdmodelo.put("Falcao Orbital",0);
        this.qntdmodelo.put("Holo",0);
        this.qntdmodelo.put("Nautilus",0);
        this.qntdmodelo.put("Sentinela",0);
        this.qntdmodelo.put("Tita",0);
        this.qntdunitemp = 0;
        this.androideSelecionado = null;
        this.almoxarifado = new Almoxarifado();
        carregarEstoqueCSV("dados/estoque.csv");
        cadastrarAndroide("dados/androides.csv");
    }

    public void carregarEstoqueCSV(String caminhoCSV) {
        List<String[]> linhas = LeitorCSV.lerArquivo(caminhoCSV);
        for (String[] linha : linhas) {
            try {
                Insumos insumo = Insumos.fromCodigo(linha[0]);
                int quantidade = Integer.parseInt(linha[1]);
                this.almoxarifado.definirQuantidade(insumo, quantidade);
            } catch (AlmoxarifadoException | NumberFormatException e) {
                System.out.println("Erro ao carregar insumo: " + e.getMessage());
            }
        }
    }

    public void reporAlmoxarifado() {
        this.almoxarifado.repor();
        System.out.println("Almoxarifado reposto com sucesso!");
        System.out.println(this.almoxarifado.gerarResumoEstoque());
    }

    public static void esperarEnter(Scanner sc) {
        System.out.println("\nAperte Enter para continuar...");
        sc.nextLine();
    }

    public void passarTempo(){
        this.unitempo++;
        this.qntdunitemp++;

        if(this.unitempo==5){
            this.unitempo=0;
            System.out.println("_-_-_-_-_-_-_-_-_-_-_-_UM TURNO SE PASSSOU!_-_-_-_-_-_-_-_-_-_-_-_");
            this.turno+=1;
            for (Androide androide : this.androidesCadastrados) {
                if (androide.verificaAtivo()) {
                    androide.danificarAndroide();
                }
            }
        }
    }

    public static void limparTela() {
        System.out.println("\n".repeat(50));
    }

    public void cadastrarAndroide(String nome,int idade,int exp, int bateria, int lubrificacao, int estabilidade, int nivel, String modelo){
        Androide androide = switch (modelo) {
            case "Falcao" -> new Falcao(nome, idade,exp,bateria,lubrificacao,estabilidade,nivel);
            case "Falcao Orbital" -> new FalcaoOrbital(nome, idade,exp,bateria,lubrificacao,estabilidade,nivel);
            case "Holo" -> new Holo(nome,idade,exp,bateria,lubrificacao,estabilidade,nivel);
            case "Sentinela" -> new Sentinela(nome, idade,exp,bateria,lubrificacao,estabilidade,nivel);
            case "Nautilus" -> new Nautilus(nome, idade,exp,bateria,lubrificacao,estabilidade,nivel);
            case "Tita" -> new Tita(nome, idade,exp,bateria,lubrificacao,estabilidade,nivel);
            default -> throw new IllegalArgumentException("Modelo inválido: " + modelo);
        };

        if (this.androidesCadastrados.isEmpty()){
            this.androideSelecionado = androide;
            System.out.println("O androide foi selecioado automaticamente!");
        }

        System.out.println("Seu androide foi cadastrado com sucesso!");
        this.androidesCadastrados.add(androide);
        this.qntdcriados++;
    }
    public void cadastrarAndroide(String arquivoAndroidCSV){
        List<String[]> dados = LeitorCSV.lerArquivo(arquivoAndroidCSV);

        for (String[] linhaCSV : dados) {
            if (linhaCSV.length < 8) {
                continue;
            }
            try {
                //modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade
                String modelo    = linhaCSV[0].trim().toUpperCase();
                String nome      = linhaCSV[1];
                int idade        = Integer.parseInt(linhaCSV[2].trim());
                int nivel        = Integer.parseInt(linhaCSV[3].trim());
                int exp          = Integer.parseInt(linhaCSV[4].trim());
                int bateria      = Integer.parseInt(linhaCSV[5].trim());
                int lubrificacao = Integer.parseInt(linhaCSV[6].trim());
                int estabilidade = Integer.parseInt(linhaCSV[7].trim());

                Androide androide = switch (modelo) {
                    case "FALCAO" -> new Falcao(nome, idade, exp, bateria, lubrificacao, estabilidade, nivel);
                    case "FALCAO_ORBITAL" -> new FalcaoOrbital(nome, idade, exp, bateria, lubrificacao, estabilidade, nivel);
                    case "HOLO" -> new Holo(nome, idade, exp, bateria, lubrificacao, estabilidade, nivel);
                    case "SENTINELA" -> new Sentinela(nome, idade, exp, bateria, lubrificacao, estabilidade, nivel);
                    case "NAUTILUS" -> new Nautilus(nome, idade, exp, bateria, lubrificacao, estabilidade, nivel);
                    case "TITA" -> new Tita(nome, idade, exp, bateria, lubrificacao, estabilidade, nivel);
                    default -> throw new AndroideInvalidoException("Modelo inválido: " + modelo);
                };

                if (this.androidesCadastrados.add(androide)) {
                    if (this.androideSelecionado == null) {
                        this.androideSelecionado = androide;
                        System.out.println("O androide foi selecioado automaticamente!");
                    }
                    System.out.println("Seu androide foi cadastrado com sucesso!");
                    this.qntdcriados++;
                } else {
                    System.out.println("Androide duplicado ignorado: " + nome);
                }
            } catch (AndroideInvalidoException | NumberFormatException e) {
                System.out.println("Linha de androide ignorada: " + e.getMessage());
            }
        }
    }

    public void cadastrarAndroide(){
        Scanner leitor = new Scanner(System.in);

        try {
            System.out.println("Digite o nome do Androide:");
            String nome = leitor.nextLine();
            if (nome.trim().isEmpty()) {
                throw new AndroideInvalidoException("Nome não pode ser vazio.");
            }
            if (nome.contains(";")) {
                throw new AndroideInvalidoException("Nome não pode ter ';' ");
            }

            System.out.println("Digite a idade do Androide:");
            int idade;
            try {
                idade = Integer.parseInt(leitor.nextLine().trim());
            } catch (NumberFormatException e) {
                throw new AndroideInvalidoException("Idade inválida! Digite um número inteiro.", e);
            }
            if (idade < 0) {
                throw new AndroideInvalidoException("Idade não pode ser negativa.");
            }

            System.out.println("Qual o modelo do Androide?");
            System.out.println("1.Falcão 2.Holo 3.Sentinela 4.Nautilus 5.Titã 6.Falcão Orbital");
            String modelo = leitor.nextLine().trim();

            Androide androide = switch (modelo) {
                case "1" -> new Falcao(nome, idade,0,80,80,80,0);
                case "2" -> new Holo(nome, idade,0,80,80,80,0);
                case "3" -> new Sentinela(nome, idade,0,80,80,80,0);
                case "4" -> new Nautilus(nome, idade,0,80,80,80,0);
                case "5" -> new Tita(nome, idade,0,80,80,80,0);
                case "6" -> new FalcaoOrbital(nome, idade,0,80,80,80,0);
                default -> throw new AndroideInvalidoException("Modelo inválido: " + modelo);
            };

            if (!this.androidesCadastrados.add(androide)) {
                throw new AndroideInvalidoException("Androide duplicado! Já existe um androide idêntico cadastrado.");
            }

            System.out.println("Seu androide foi cadastrado com sucesso!");
            if (this.androideSelecionado == null) {
                this.androideSelecionado = androide;
                System.out.println("O androide foi selecioado automaticamente!");
            }
            this.qntdcriados++;
        } catch (AndroideInvalidoException e) {
            System.out.println("Erro no cadastro: " + e.getMessage());
        }
    }

    public void listarAndroides(){
        if (this.androidesCadastrados.isEmpty()){
            System.out.println("Você ainda não cadastrou nenhum androide!");
            return;
        }

        System.out.println("Androides cadastrados no sistema:");
        for (Androide androide : this.androidesCadastrados){
            androide.exibirInformacoes();
        }


    }

    public void removerAndroide(Androide androide){
        this.androidesCadastrados.remove(androide);
        if (androide == this.androideSelecionado) {
            this.androideSelecionado = this.androidesCadastrados.isEmpty()
                    ? null
                    : this.androidesCadastrados.iterator().next();
        }
    }

    public void selecionarAndroide(Scanner leitor) {
        try {
            if (this.androidesCadastrados.isEmpty()) {
                throw new AndroideInvalidoException("Nenhum androide cadastrado!");
            }
            List<Androide> lista = new ArrayList<>(this.androidesCadastrados);
            System.out.println("Selecione o androide:");
            for (int i = 0; i < lista.size(); i++) {
                Androide a = lista.get(i);
                System.out.println((i + 1) + ". [" + a.getCodigoModelo() + "] " + a.getNome() + " (nível " + a.getNivel() + ")");
            }
            int escolha;
            try {
                escolha = Integer.parseInt(leitor.nextLine().trim()) - 1;
            } catch (NumberFormatException e) {
                throw new AndroideInvalidoException("Seleção inválida! Digite um número inteiro.", e);
            }
            if (escolha < 0 || escolha >= lista.size()) {
                throw new AndroideInvalidoException("Índice de androide fora da faixa: " + (escolha + 1));
            }
            this.androideSelecionado = lista.get(escolha);
            System.out.println("Androide selecionado: " + this.androideSelecionado.getNome());
        } catch (AndroideInvalidoException e) {
            System.out.println(e.getMessage());
        }
    }

    public void usarHabilidadeEspecial(Scanner leitor) {
        if (this.androideSelecionado == null) {
            System.out.println("Nenhum androide selecionado!");
            return;
        }
        try {
            if (this.androideSelecionado instanceof Voador && this.androideSelecionado instanceof Autodidata) {
                System.out.println("Escolha a habilidade especial:");
                System.out.println("1. Voar | 2. Aprender por Reforço");
                String escolha = leitor.nextLine().trim();
                if ("1".equals(escolha)) {
                    ((Voador) this.androideSelecionado).voar();
                    System.out.println("Voo de calibração realizado!");
                    passarTempo();
                } else if ("2".equals(escolha)) {
                    ((Autodidata) this.androideSelecionado).aprenderPorReforco();
                    System.out.println("Aprendizado por reforço concluído!");
                    passarTempo();
                } else {
                    System.out.println("Opção de habilidade inválida!");
                }
            } else if (this.androideSelecionado instanceof Voador) {
                ((Voador) this.androideSelecionado).voar();
                System.out.println("Voo de calibração realizado!");
                passarTempo();
            } else if (this.androideSelecionado instanceof Holografico) {
                ((Holografico) this.androideSelecionado).projetarHolograma();
                System.out.println("Projeção holográfica realizada!");
                passarTempo();
            } else if (this.androideSelecionado instanceof Submersivel) {
                ((Submersivel) this.androideSelecionado).submergir();
                System.out.println("Submersão no tanque realizada!");
                passarTempo();
            } else if (this.androideSelecionado instanceof AutoReparavel) {
                ((AutoReparavel) this.androideSelecionado).executarAutoReparo();
                System.out.println("Auto-reparo executado!");
                passarTempo();
            } else {
                System.out.println("Este modelo não possui habilidade especial.");
            }
        } catch (AtividadeNaoPermitidaException e) {
            System.out.println(e.getMessage());
        }
    }

    public void menuArquivosCSV(Scanner leitor) {
        System.out.println("--- ARQUIVOS CSV ---");
        System.out.println("1. Exportar Estatísticas (CSV)");
        System.out.println("2. Importar Androides (CSV)");
        System.out.println("3. Exportar Androides (CSV)");
        System.out.println("0. Voltar");
        String escolha = leitor.nextLine().trim();
        switch (escolha) {
            case "1":
                exportarEstatisticasCSV();
                break;
            case "2":
                System.out.println("Digite o caminho do arquivo CSV (ex: ../dados/androides.csv):");
                String caminho = leitor.nextLine().trim();
                cadastrarAndroide(caminho);
                break;
            case "3":
                try {
                    SaidaArquivosCSV.exportarCSV(this.androidesCadastrados);
                    System.out.println("Androides exportados com sucesso!");
                } catch (ArquivoException e) {
                    System.out.println(e.getMessage());
                }
                break;
            case "0":
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    public void contarQntdModelos(){
        for (String chave : this.qntdmodelo.keySet()) {
            this.qntdmodelo.put(chave, 0);
        }
        if (!(this.androidesCadastrados.isEmpty())){
            for (Androide androide : this.androidesCadastrados){
                if (androide instanceof FalcaoOrbital){ this.qntdmodelo.put("Falcao Orbital", this.qntdmodelo.get("Falcao Orbital")+1);}
                else if (androide instanceof Falcao){ this.qntdmodelo.put("Falcao", this.qntdmodelo.get("Falcao")+1);}
                else if (androide instanceof Holo){ this.qntdmodelo.put("Holo", this.qntdmodelo.get("Holo")+1);}
                else if (androide instanceof Nautilus){ this.qntdmodelo.put("Nautilus", this.qntdmodelo.get("Nautilus")+1);}
                else if (androide instanceof Sentinela){ this.qntdmodelo.put("Sentinela", this.qntdmodelo.get("Sentinela")+1);}
                else if (androide instanceof Tita){ this.qntdmodelo.put("Tita", this.qntdmodelo.get("Tita")+1);}
            }
        }
    }

    public void maiorNivel(){
        int m = 0;
        Androide maior = null;

        for (Androide androide : this.androidesCadastrados){
            if (androide.getNivel() >= m){
                m = androide.getNivel();
                maior = androide;
            }
        }

        if (maior == null){
            System.out.println("Nenhum androide cadastrado.");
            return;
        }

        System.out.println("Maior nível: " + maior.getNome() + " (nível " + m + ")");
    }

    public void menorNivel(){
        int m = Integer.MAX_VALUE;
        Androide menor = null;

        for (Androide androide : this.androidesCadastrados){
            if (androide.getNivel() <= m){
                m = androide.getNivel();
                menor = androide;
            }
        }

        if (menor == null){
            System.out.println("Nenhum androide cadastrado.");
            return;
        }

        System.out.println("Menor nível: " + menor.getNome() + " (nível " + m + ")");
    }

    public void estatisticasDaOficina(){
        int ativos=0;
        int inativos=0;

        if (this.androidesCadastrados.isEmpty()){
            System.out.println("Nenhum androide cadastrado.");
            System.out.println(this.almoxarifado.gerarResumoEstoque());
            return;
        }

        System.out.println("----------->Exibindo estatisticas<---------");
        System.out.println("Quantidade de Androides por modelo:");

        contarQntdModelos();
        for (Map.Entry<String, Integer> item : this.qntdmodelo.entrySet()) {
            System.out.println(" ╚" + item.getKey() + ": " + item.getValue() + " unidades");
        }

        System.out.println("-----------------");

        menorNivel();
        maiorNivel();

        System.out.println("-----------------");

        for (Androide androide : this.androidesCadastrados){
            if(androide.verificaAtivo()){
                ativos++;
            }
            else if (!(androide.verificaAtivo())) inativos++;
        }


        System.out.println("Quantidade de Androides Ativos: " + ativos
                          + "\nQuantidade de Androides Inativos: " + inativos
                          + "\nQuantidade de Androides Criados: " + this.qntdcriados);

        System.out.println("-----------------");

        System.out.println("Turno atual: " + this.turno
                          + "\nQuantidade de unidade de tempo gastas: " + this.qntdunitemp);

        System.out.println("-----------------");
        System.out.println(this.almoxarifado.gerarResumoEstoque());

        System.out.println("--------------------------------------");
    }
    
    public void exportarEstatisticasCSV(){
        contarQntdModelos();

        int ativos = 0;
        int inativos = 0;
        Androide maior = null;
        Androide menor = null;

        for (Androide androide : this.androidesCadastrados) {
            if (androide.verificaAtivo()) {
                ativos++;
            } else {
                inativos++;
            }
            if (maior == null || androide.getNivel() > maior.getNivel()) {
                maior = androide;
            }
            if (menor == null || androide.getNivel() < menor.getNivel()) {
                menor = androide;
            }
        }

        Map<String, String> est = new LinkedHashMap<>();
        est.put("TOTAL_ANDROIDES_CRIADOS", String.valueOf(this.qntdcriados));
        est.put("FALCAO",                  String.valueOf(this.qntdmodelo.getOrDefault("Falcao", 0)));
        est.put("FALCAO_ORBITAL",          String.valueOf(this.qntdmodelo.getOrDefault("Falcao Orbital", 0)));
        est.put("HOLO",                    String.valueOf(this.qntdmodelo.getOrDefault("Holo", 0)));
        est.put("NAUTILUS",                String.valueOf(this.qntdmodelo.getOrDefault("Nautilus", 0)));
        est.put("SENTINELA",               String.valueOf(this.qntdmodelo.getOrDefault("Sentinela", 0)));
        est.put("TITA",                    String.valueOf(this.qntdmodelo.getOrDefault("Tita", 0)));
        est.put("ANDROIDE_MAIOR_NIVEL", maior == null ? "Nenhum" : maior.getNome() + " (nivel " + maior.getNivel() + ")");
        est.put("ANDROIDE_MENOR_NIVEL", menor == null ? "Nenhum" : menor.getNome() + " (nivel " + menor.getNivel() + ")");
        est.put("ANDROIDES_ATIVOS",        String.valueOf(ativos));
        est.put("ANDROIDES_DESATIVADOS",   String.valueOf(inativos));
        est.put("TURNO_ATUAL",             String.valueOf(this.turno));
        est.put("TURNO_TEMPO_UTILIZADO",   String.valueOf(this.unitempo));

        for (Map.Entry<Insumos, Integer> entry : this.almoxarifado.getEstoque().entrySet()) {
            est.put("INSUMO_" + entry.getKey().name(), String.valueOf(entry.getValue()));
        }

        try {
            SaidaArquivosCSV.exportarCSV(est);
            System.out.println("Estatísticas exportadas com sucesso!");
        } catch (ArquivoException e) {
            System.out.println(e.getMessage());
        }
    }



    public void telaInicial(){
        Scanner leitor = new Scanner(System.in);
        String opcao;


        limparTela();
        System.out.println(Telas.INICIAL);
        opcao = leitor.nextLine();

        switch (opcao){
            case "1":
                telaSistema(Telas.SISTEMA);
                break;
            case "2":
                if (this.androideSelecionado != null) {
                    telaAndroide(this.androideSelecionado.getNome());
                } else {
                    telaAndroideVazio(Telas.ANDROIDEER1);
                }
                break;
            case "0":
                System.exit(0);
            default:
                System.out.println("Opção invalida!");
                telaInicial();
        }

        telaInicial();
    }

    public void telaSistema(String texto){
        Scanner leitor = new Scanner(System.in);
        String opcao;

        limparTela();

        if (texto == null){
            texto = Telas.SISTEMAER0;
        }else {
            texto = Telas.SISTEMA;
        }

        System.out.println(texto);
        opcao = leitor.nextLine();


        switch (opcao){
            case "1":
                cadastrarAndroide();
                break;
            case "2":
                listarAndroides();
                break;
            case "3":
                estatisticasDaOficina();
                break;
            case "4":
                menuArquivosCSV(leitor);
                break;
            case "5":
                reporAlmoxarifado();
                break;
            case "6":
                telaInicial();
                break;
            case "0":
                System.exit(0);
            default:
                telaSistema(null);


        }

        esperarEnter(leitor);
        telaSistema(texto);
    }

    public void telaAndroideVazio(String texto){
        System.out.println(texto);
        Scanner leitor = new Scanner(System.in);
        String opcao;

        opcao = leitor.nextLine();

        switch (opcao){
            case "1":
                cadastrarAndroide();
                esperarEnter(leitor);
                String nome = this.androideSelecionado.getNome();
                telaAndroide(Telas.ConstruirTelaAndroide(nome));
                break;
            case "2":
                telaInicial();
                break;
            case "0":
                System.exit(0);
            default:
                telaAndroideVazio(Telas.ANDROIDEER1EX0);

        }
    }


    public void telaAndroide(String texto){
        Scanner leitor = new Scanner(System.in);
        String opcao;



        limparTela();
        if(this.androidesCadastrados.isEmpty()){
            telaAndroideVazio(Telas.ANDROIDEER1);
        }

        String nome = this.androideSelecionado.getNome();
        String codigoModelo = this.androideSelecionado.getCodigoModelo();

        if (texto == null){
            System.out.println(Telas.ConstruirTelaAndroideEr0(nome, codigoModelo));
        }else{
            System.out.println(Telas.ConstruirTelaAndroide(nome, codigoModelo));
        }

        opcao = leitor.nextLine();

        switch (opcao){
            case "1":
                if (this.androideSelecionado.verificaTreinar()) {
					System.out.println("Treino Realizado com sucesso");
                    passarTempo();
                }
                break;
            case "2":
                if (this.androideSelecionado.verificaMapear()) {
					System.out.println("Setor mapeado com sucesso");
                    passarTempo();
                }
                break;
            case "3":
                if (this.androideSelecionado.verificaDiagnostico()) {
					System.out.println("Diagnóstico feito com sucesso");
                    passarTempo();
                }
                break;
            case "4":
                Insumos[] lista = Insumos.values();
                System.out.println("Escolha o insumo:");
                for (int i = 0; i < lista.length; i++) {
                    System.out.println((i + 1) + ". " + lista[i].getDescricao()
                            + " (estoque: " + this.almoxarifado.getEstoque().get(lista[i]) + ")");
                }
                try {
                    int escolha = Integer.parseInt(leitor.nextLine()) - 1;
                    if (escolha >= 0 && escolha < lista.length) {
                        if (this.androideSelecionado.verLubrificar(lista[escolha], this.almoxarifado)) {
							System.out.println("Lubrificação feito com sucesso");
                            passarTempo();
                        }
                    } else {
                        System.out.println("Opção de insumo inválida!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Digite um número válido!");
                }
                break;
            case "5":
                removerAndroide(this.androideSelecionado);
                System.out.println("O Androide selecionado foi removido! Você será redirecionado para pagina principal");
                esperarEnter(leitor);
                telaInicial();
                break;
            case "6":
                telaInicial();
                break;
            case "7":
                this.androideSelecionado.exibirInformacoes();
                break;
            case "8":
                this.androideSelecionado.exibirEstadoAtual();
                break;
            case "9":
                if (this.androideSelecionado.verificaRecarregar()) {
					System.out.println("Regarregamento feito com sucesso");
                    passarTempo();
                }
                break;
            case "10":
                if (this.androideSelecionado.verDisputaRob()) {
					System.out.println("Disputa ocorreu com sucesso");
                    passarTempo();
                }
                break;
            case "11":
                usarHabilidadeEspecial(leitor);
                break;
            case "12":
                selecionarAndroide(leitor);
                break;
            case "0":
                System.exit(0);
            default:
                telaAndroide(null);
        }

        esperarEnter(leitor);
        telaAndroide("sem erros");
    }
}
