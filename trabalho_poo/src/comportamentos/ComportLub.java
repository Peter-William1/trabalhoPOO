package comportamentos;

public enum ComportLub {
    LUBRIFICADO("Lubrificando"), RESSECADO("Ressecado");

    private final String estado;


    ComportLub(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public static ComportLub verificaEstado(int lubri){
        if (lubri<50){
            return RESSECADO;
        }
        return LUBRIFICADO;
    }
}
