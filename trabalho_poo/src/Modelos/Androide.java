package Modelos;

public abstract class Androide {
    private String nome;
    private int idade;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;
    private int integridade;


    public Androide(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade){
        this.nome = nome;
        this.experiencia=experiencia;
        this.bateria=bateria;
        this.lubrificacao=lubrificacao;
        this.integridade=bateria+lubrificacao+estabilidade;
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



}

