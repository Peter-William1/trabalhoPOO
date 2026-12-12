package Modelos;

import HabilidadesEspeciais.AutoReparavel;

public class Tita extends Androide implements AutoReparavel {
    public Tita(String nome,int idade, int experiencia, int bateria,int lubrificacao, int estabilidade,int nivel) {
        super(nome,idade, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }

    @Override
    public void executarAutoReparo() {
        System.out.println("Auto-reparo ativado.");
    }

}
