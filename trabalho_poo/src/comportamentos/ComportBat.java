package comportamentos;

/**
 * Define o comportamento a ser exibido pelo atributo bateria no Androide
 *
 * @author Peter William Borges e Silva
 */

public enum ComportBat {
    BATBAIXA("Bateria baixa"), CARREGADO("Carregado");

    private final String estado;


    ComportBat(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public static ComportBat verificaEstado(int bateria){
        if (bateria < 50) {
            return BATBAIXA;
        }
        return CARREGADO;
    }
}
