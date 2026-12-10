package excecoes;

/**
 * Condensa todas as falhas de validação de dados, duplicidade ou
 * seleção inválida de androides na oficina.
 *
 * @author Pedro Henrique Gonçalves Borgerth
 */
public class AndroideInvalidoException extends Exception {

    public AndroideInvalidoException(String mensagem) {
        super(mensagem);
    }

    // Condensa erros de conversão ou índice do Java (NumberFormatException, IndexOutOfBoundsException)
    public AndroideInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
