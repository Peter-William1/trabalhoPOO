package Modelos;

import HabilidadesEspeciais.Voador;

public class Falcao extends Androide implements Voador{
    public Falcao(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade, int nivel) {
        super(nome, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }

    @Override
    public void voar() {
        System.out.println("O falcão está voando!");
    }

}
