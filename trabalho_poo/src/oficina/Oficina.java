package oficina;

import Modelos.Falcao;
import excecoes.AndroideInvalidoException;
import java.util.*;
import Modelos.*;


public class Oficina {
    private int unitempo;
    private int turno;
    private HashSet<Androide> androidesCadastrados;
    private int qntdcriados;
    private Map<String, Integer> qntdmodelo;
    private int qntdunitemp;
    private Androide androideSelecionado;

    public Oficina(){
        this.unitempo =0;
        this.turno = 0;
        this.androidesCadastrados = new HashSet<>();
        this.qntdcriados = 0;
        this.qntdmodelo = new HashMap<>();
        this.qntdmodelo.put("Falcao",0);
        this.qntdmodelo.put("Holo",0);
        this.qntdmodelo.put("Nautilus",0);
        this.qntdmodelo.put("Sentinela",0);
        this.qntdmodelo.put("Tita",0);
        this.qntdunitemp = 0;
        this.androideSelecionado = null;

    }

    public void passarTempo(){
        if(this.unitempo==5){
            this.unitempo=0;
            this.turno+=1;
        }

        this.unitempo++;
    }

    public static void limparTela() {
        System.out.println("\n".repeat(50));
    }

    public void telaAndroide(){
        System.out.println(">_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_<" +
                "|  1.Treinar no Circuito                 2.Mapear Setor |"+
                "|  3.Executar Diagnóstico                    4.Lubrificar                  |"+
                "|  6.Encerrar Sistema              |"+
                ">_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_<");
    }

    public void selecaoInicio(){

    }

    public void cadastrarAndroide(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o nome do Androide:");
        String nome = leitor.nextLine();

        System.out.println("Digite a idade do Androide:");
        int idade = Integer.parseInt(leitor.nextLine());



        System.out.println("Qual o modelo do Androide?");
        System.out.println("1.Falcão 2.Holo 3.Sentinela 4.Nautilus 5.Titã");
        String modelo = leitor.nextLine();

        Androide androide = switch (modelo) {
            case "1" -> new Falcao(nome, idade,0,80,80,80,0);
            case "2" -> new Holo(nome, idade,0,80,80,80,0);
            case "3" -> new Sentinela(nome, idade,0,80,80,80,0);
            case "4" -> new Nautilus(nome, idade,0,80,80,80,0);
            case "5" -> new Tita(nome, idade,0,80,80,80,0);
            default -> throw new IllegalArgumentException("Modelo inválido: " + modelo);
        };



        this.androidesCadastrados.add(androide);
        this.qntdcriados++;



        System.out.println("Seu androide foi cadastrado com sucesso!");

    }

    public void listarAndroides(){
        System.out.println("Androides cadastrados no sistema:");
        for (Androide androide : this.androidesCadastrados){
            androide.exibirInformacoes();
        }


    }

    public void removerAndroide(Androide androide){
        this.androidesCadastrados.remove(androide);
    }

    public void contarQntdModelos(){
        if (!(this.androidesCadastrados.isEmpty())){
            for (Androide androide : this.androidesCadastrados){
                if (androide instanceof Falcao){ this.qntdmodelo.put("Falcao", this.qntdmodelo.get("Falcao")+1);}
                if (androide instanceof Holo){ this.qntdmodelo.put("Holo", this.qntdmodelo.get("Holo")+1);}
                if (androide instanceof Nautilus){ this.qntdmodelo.put("Nautilus", this.qntdmodelo.get("Nautilus")+1);}
                if (androide instanceof Sentinela){ this.qntdmodelo.put("Sentinela", this.qntdmodelo.get("Sentinela")+1);}
                if (androide instanceof Tita){ this.qntdmodelo.put("Tita", this.qntdmodelo.get("Tita")+1);}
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
        int m = 0;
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
                          + "\nQuantidade de Androides Inativos: " + inativos);

        System.out.println("-----------------");

        System.out.println("Turno atual: " + this.turno
                          + "\nQuantidade de unidade de tempo gastas: " + this.qntdunitemp);


        System.out.println("--------------------------------------");
    }

    public void telaInicial(){
        Scanner leitor = new Scanner(System.in);
        String opcao;


        limparTela();
        System.out.println(Telas.INICIAL);
        opcao = leitor.nextLine();

        switch (opcao){
            case "1":
                telaSistema();
                break;
            case "2":
                telaAndroide();
                break;
            case "0":
                break;
            default:
                System.out.println("Opção invalida!");
                telaInicial();
        }
    }

    public void telaSistema(String tela){
        Scanner leitor = new Scanner(System.in);
        String opcao;

        limparTela();
        System.out.println(tela);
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
                break;
            case "0":
                telaInicial();
                break;
            default:
                telaSistema(tela);


        }

        telaSistema();
    }

    public void telaSistema(){
        Scanner leitor = new Scanner(System.in);
        String opcao;

        limparTela();
        System.out.println(Telas.SISTEMA);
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
                break;
            case "0":
                telaInicial();
                break;
            default:
                telaSistema(Telas.SISTEMAER0);


        }

        telaSistema();
    }
}
