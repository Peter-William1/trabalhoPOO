import Enums.ComportBat;
import Enums.ComportEst;
import Enums.ComportInt;
import Enums.ComportLub;

public abstract class Androide {
    private String nome;
    private int idade;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;
    private int integridade;
    private Boolean ativo=false;


    public Androide(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade){
        this.nome = nome;
        this.experiencia=experiencia;
        this.bateria=bateria;
        this.lubrificacao=lubrificacao;
        this.integridade=(bateria+lubrificacao+estabilidade)/3;
        this.ativo= true;
    }

    public void exibirInformacoes(){
        System.out.println("---INFORMACOES---" +
                "\n Nome: " + this.nome +
                "\n Idade: " + this.idade +
                "\n Porcentagem da bateria: " + this.bateria +
                "\n EXP: " + this.experiencia +
                "\n Lubrificação: " + this.lubrificacao +
                "\n Estabilidade: " + this.estabilidade +
                "\n Integridade: " + this.integridade);


    }

    public void exibirEstadoAtual(){
        System.out.println("Integridade" + ComportInt.verificaEstado(this.integridade)
                        + "\n Bateria" + ComportBat.verificaEstado(this.bateria)
                        + "\n Lubrificação" + ComportLub.verificaEstado(this.lubrificacao)
                        + "\n Estabilidade:" + ComportEst.verificaEstado(this.estabilidade)

        );
    }





}

