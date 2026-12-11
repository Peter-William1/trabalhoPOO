package Modelos;

import HabilidadesEspeciais.Holografico;

public class Holo extends Androide implements Holografico{
    public Holo(String nome, int experiencia, int bateria,int lubrificacao, int estabilidade) {
        super(nome, experiencia, bateria,lubrificacao,estabilidade);
    }
    
    @Override
    public void projetarHolograma() {
        System.out.println("Projeção de holograma ativada.");
    }
}
