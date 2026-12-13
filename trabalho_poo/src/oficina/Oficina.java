package oficina;

import excecoes.AndroideInvalidoException;
import java.util.*;
import Modelos.*;
import EntradaSaidaCSV.LeitorCSV;
import Almoxarifado.Almoxarifado;
import Almoxarifado.Insumos;
import excecoes.AlmoxarifadoException;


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
				//modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade
				String modelo    = linhaCSV[0];
				String nome      = linhaCSV[1];
				int idade        = linhaCSV[2];
				int nivel        = linhaCSV[3];
				int exp          = linhaCSV[4];
				int bateria      = linhaCSV[5];
				int lubrificacao = linhaCSV[6];
				int estabilidade = linhaCSV[7];
				
			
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
    }

    public void cadastrarAndroide(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o nome do Androide:");
        String nome = leitor.nextLine();

        System.out.println("Digite a idade do Androide:");
        int idade = Integer.parseInt(leitor.nextLine());


        System.out.println("Qual o modelo do Androide?");
        System.out.println("1.Falcão 2.Holo 3.Sentinela 4.Nautilus 5.Titã 6.Falcão Orbital");
        String modelo = leitor.nextLine();

        Androide androide = switch (modelo) {
            case "1" -> new Falcao(nome, idade,0,80,80,80,0);
            case "2" -> new Holo(nome, idade,0,80,80,80,0);
            case "3" -> new Sentinela(nome, idade,0,80,80,80,0);
            case "4" -> new Nautilus(nome, idade,0,80,80,80,0);
            case "5" -> new Tita(nome, idade,0,80,80,80,0);
            case "6" -> new FalcaoOrbital(nome, idade,0,80,80,80,0);
            default -> throw new IllegalArgumentException("Modelo inválido: " + modelo);
        };

        System.out.println("Seu androide foi cadastrado com sucesso!");
        if (this.androidesCadastrados.isEmpty()){
            this.androideSelecionado = androide;
            System.out.println("O androide foi selecioado automaticamente!");
        }

        this.androidesCadastrados.add(androide);
        this.qntdcriados++;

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
		Map<String, String> est = new LinkedHashMap<>();
		est.put("TOTAL_ANDROIDES_CRIADOS", String.valueOf(this.qntdmodelo.entrySet()));
		
		est.put("FALCAO",         String.valueOf(totalTreinos));
		est.put("FALCAO_ORBITAL", String.valueOf(totalTreinos));
		est.put("HOLO",           String.valueOf(totalTreinos));
		est.put("NAUTILUS",       String.valueOf(totalTreinos));
		est.put("SENTINELA",      String.valueOf(totalTreinos));
		est.put("TITA",           String.valueOf(totalTreinos));
		
		est.put("ANDROIDE_MAIOR_NIVEL",     maiorNivel());
		est.put("ANDROIDE_MENOR_NIVEL",     menorNivel());
		est.put("ANDROIDES_ATIVOS",         menorNivel());
		est.put("ANDROIDES_DESATIVADOS",    menorNivel());
		est.put("TURNO_ATUAL",              menorNivel());
		est.put("TURNO_TEMPO_UTILIZADO",    menorNivel());
		est.put("INSUMOS_ALMOXARIFADO",    menorNivel());

		
        
// Na Ação 15:
SaidaArquivosCSV.exportarEstatisticas(stats);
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
                System.out.println(" ");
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
                telaAndroide(Telas.ConstruirTelaAndroide(this.androideSelecionado.getNome()));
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

        if (texto == null){
            System.out.println(Telas.ConstruirTelaAndroideEr0(nome));
        }else{
            System.out.println(Telas.ConstruirTelaAndroide(nome));
        }

        opcao = leitor.nextLine();

        switch (opcao){
            case "1":
               this.androideSelecionado.verificaTreinar();
               passarTempo();
                break;
            case "2":
                this.androideSelecionado.verificaMapear();
                passarTempo();
                break;
            case "3":
                this.androideSelecionado.verificaDiagnostico();
                passarTempo();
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
                this.androideSelecionado.verificaRecarregar();
                passarTempo();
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
