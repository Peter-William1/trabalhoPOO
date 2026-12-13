package comportamentos;

/**
 * Define o valor a ser incrementado ou decrescido em um atibruto em relação com o nivel do Androide
 *
 * @author Peter William Borges e Silva
 */

public enum ModificadorNivel {
    N09(0), N19(1), N29(2), N39(3), N49(4), N59(5), N69(6), N79(7), N89(8), N99(9);

    private final int modificador;

    ModificadorNivel(int modificador) {
        this.modificador = modificador;
    }

    public int getValor() {
        return modificador;
    }

    public static ModificadorNivel getModificador(int atributo) {
        if (atributo <= 9) {
            return N09;
        } else if (atributo <= 19) {
            return N19;
        } else if (atributo <= 29) {
            return N29;
        } else if (atributo <= 39) {
            return N39;
        } else if (atributo <= 49) {
            return N49;
        } else if (atributo <= 59) {
            return N59;
        } else if (atributo <= 69) {
            return N69;
        } else if (atributo <= 79) {
            return N79;
        } else if (atributo <= 89) {
            return N89;
        } else if (atributo <= 99) {
            return N99;
        }

        return N09;
    }
}
