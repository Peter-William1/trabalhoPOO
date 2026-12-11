import Enums.*;

public abstract class Androide {
    private String nome;
    private int idade;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;
    private int integridade;
    private int nivel;
    private Boolean ativo=false;


    public Androide(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade, int nivel){
        this.nome = nome;
        this.experiencia=experiencia;
        this.bateria=bateria;
        this.lubrificacao=lubrificacao;
        this.integridade=(bateria+lubrificacao+estabilidade)/3;
        this.nivel = nivel;
        this.ativo= verificaAtivo();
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
    public void atualizaIntegridade(){
        if (this.bateria == 0){
            this.integridade = 0;
        }
        else if (this.estabilidade == 0){
            this.integridade = 0;
        }
        else if (this.lubrificacao == 0){
            this.integridade = 0;
        }
        else{
            this.integridade=(this.bateria+this.lubrificacao+this.estabilidade)/3;
        }
    }

    public Boolean verificaAtivo(){
        if(this.integridade == 0){
            this.ativo = false;
            return false;
        }
        return true;
    }

    public void treinarNoCircuito(int modificador){}

    public void verificaTreinar(){
        if (verificaAtivo()){
            if (this.integridade < 40 ){
                System.out.println("Integridade insuficiente para realizar essa ação!");
            }else if (this.bateria < 20 ){
                System.out.println("Bateria insuficiente para realizar essa ação!");
            }else if (lubrificacao <20) {
                System.out.println("Lubrificação insuficiente para realizar essa ação!");
            }else{
                int modificador = ModificadorNivel.getModificador(this.nivel);
                treinarNoCircuito(modificador);
            }
        }
        System.out.println("Androide Desativado!");
    }


    public void mapearSetor(int modificador){}

    public void verificaMapear(){
        if (verificaAtivo()){
            if (this.integridade <= 20){
                System.out.println("Integridade insuficiente para realizar essa ação!");
            }else if (this.bateria < 15){
                System.out.println("Bateria insuficiente para realizar essa ação!");
            }else if (this.lubrificacao < 15){
                System.out.println("Lubrificação insuficiente para realizar essa ação!");
            }else {
                int modificador = ModificadorNivel.getModificador(this.nivel);
                mapearSetor(modificador);
            }

        }
    }







}

