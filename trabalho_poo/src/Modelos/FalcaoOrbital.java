package Modelos;

import HabilidadesEspeciais.*;

public class FalcaoOrbital extends Falcao implements Autodidata{
    public FalcaoOrbital(String nome,int idade, int experiencia, int bateria, int lubrificacao, int estabilidade, int nivel) {
        super(nome,idade, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }

    @Override
    public void voar() {
        System.out.println("O falcão orbital está voando!");
}

    @Override
    public void aprenderPorReforco() {
        System.out.println("O falcão orbital está aprendendo!");
    }
}
