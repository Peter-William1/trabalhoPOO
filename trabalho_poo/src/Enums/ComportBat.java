package Enums;

public enum ComportBat {
    BATBAIXA("Bateria baixa"), CARREGADO("Carregado");

    private final String estado;


    ComportBat(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public ComportBat verificaEstado(int bateria){
        if (bateria < 50) {
            return BATBAIXA;
        }
        return CARREGADO;
    }
}
