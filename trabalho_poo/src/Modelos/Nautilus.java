package Modelos;

import HabilidadesEspeciais.Submersivel;

public class Nautilus extends Androide implements Submersivel{
    public Nautilus(String nome,int idade, int experiencia, int bateria,int lubrificacao, int estabilidade, int nivel) {
        super(nome,idade, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }

    @Override
    public void submergir() {
        System.out.println("Layout submersível ativado.");
    }
}
