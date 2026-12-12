package Modelos;

import HabilidadesEspeciais.Holografico;

public class Holo extends Androide implements Holografico{
    public Holo(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade, int nivel) {
        super(nome, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }
    
    @Override
    public void projetarHolograma() {
        System.out.println("Projeção de holograma ativada.");
    }
}
