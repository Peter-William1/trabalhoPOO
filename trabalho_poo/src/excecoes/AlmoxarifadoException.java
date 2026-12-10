package excecoes;

/**
 * Condensa todas as falhas de estoque ou compatibilidade de insumos
 * no almoxarifado da oficina.
 *
 * @author Pedro Henrique Gonçalves Borgerth
 */
public class AlmoxarifadoException extends Exception {

    public AlmoxarifadoException(String mensagem) {
        super(mensagem);
    }

    public AlmoxarifadoException(String nomeInsumo, String motivo) {
        super("Insumo '" + nomeInsumo + "': " + motivo);
    }
}
