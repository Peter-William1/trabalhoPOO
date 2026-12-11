package Modelos;

import HabilidadesEspeciais.Voador;

public class Falcao extends Androide implements Voador{
    public Falcao(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade) {
        super(nome, experiencia, bateria,lubrificacao,estabilidade);
    }

    @Override
    public void voar() {
        System.out.println("O falcão está voando!");
    }

}
