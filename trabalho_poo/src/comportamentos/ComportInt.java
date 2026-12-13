package comportamentos;

public enum ComportInt {
    OPERACIONAL("Operacional"), ATENCAO("Atenção"), CRITICO("Critico"), DESATIVADO("Desativado");

    private final String estado;

    ComportInt(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public static ComportInt verificaEstado(int integridade){
        if (integridade <= 0) {
            return DESATIVADO;
        }
        if (integridade > 70) {
            return OPERACIONAL;
        }
        if (integridade >= 40) {
            return ATENCAO;
        }
        return CRITICO;
    }

}
