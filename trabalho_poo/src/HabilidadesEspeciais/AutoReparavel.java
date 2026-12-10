package HabilidadesEspeciais;

import excecoes.AtividadeNaoPermitidaException;

/**
 * Define a habilidade especial de auto-reparo 
 * (utilizada pelo modelo Titã).
 *
 * @author Bernardo Peccini de Andrade
 */

public interface AutoReparavel {
    void executarAutoReparo() throws AtividadeNaoPermitidaException;
}
