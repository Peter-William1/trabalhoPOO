package Modelos;

import HabilidadesEspeciais.AutoReparavel;

public class Tita extends Androide implements AutoReparavel {
    public Tita(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade) {
        super(nome, experiencia, bateria,lubrificacao,estabilidade);
    }

    @Override
    public void executarAutoReparo() {
        System.out.println("Auto-reparo ativado.");
    }

}
