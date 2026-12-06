package excecoes;

/*
 * Condensa todas as violações de pré-requisitos ou restrições de estado
 * ao tentar executar uma atividade ou habilidade especial.
 *
 * @author Pedro Henrique Gonçalves Borgerth
 */
public class AtividadeNaoPermitidaException extends Exception {

    public AtividadeNaoPermitidaException(String mensagem) {
        super(mensagem);
    }

    public AtividadeNaoPermitidaException(String nomeAndroide, String atividade, String motivo) {
        super("[" + nomeAndroide + "] Não foi possível realizar '" + atividade + "': " + motivo);
    }
}
