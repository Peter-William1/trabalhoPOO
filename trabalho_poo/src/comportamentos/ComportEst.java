package comportamentos;

public enum ComportEst {
    ESTAVEL("Estavel"),INSTAVEL("Instavel");

    private final String estado;

    ComportEst(String estado){
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public static ComportEst verificaEstado(int estabilidade){
        if (estabilidade<50){
            return INSTAVEL;
        }
        return ESTAVEL;
    }
}
