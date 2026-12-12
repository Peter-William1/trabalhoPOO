package Modelos;

import HabilidadesEspeciais.Voador;

public class Falcao extends Androide implements Voador{
    public Falcao(String nome, int idade, int experiencia, int bateria,int lubrificacao, int estabilidade, int nivel) {
        super(nome,idade, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }

    @Override
    public void voar() {
        System.out.println("O falcão está voando!");
    }

}
