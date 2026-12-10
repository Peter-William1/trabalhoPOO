package excecoes;

/**
 * Condensa todas as falhas relacionadas a arquivos CSV (leitura, escrita,
 * codificação UTF-8, cabeçalho inválido ou dados corrompidos).
 *
 * @author Pedro Henrique Gonçalves Borgerth
 */
public class ArquivoException extends Exception {
    private final String caminhoArquivo;

    public ArquivoException(String caminhoArquivo, String mensagem) {
        super("Erro no arquivo '" + caminhoArquivo + "': " + mensagem);
        this.caminhoArquivo = caminhoArquivo;
    }

    // Condensa exceções técnicas do Java (IOException, FileNotFoundException, etc.)
    public ArquivoException(String caminhoArquivo, String mensagem, Throwable causa) {
        super("Erro no arquivo '" + caminhoArquivo + "': " + mensagem, causa);
        this.caminhoArquivo = caminhoArquivo;
    }

    public String getCaminhoArquivo() {
        return caminhoArquivo;
    }
}
