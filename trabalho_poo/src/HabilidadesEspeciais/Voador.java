package HabilidadesEspeciais;

import excecoes.AtividadeNaoPermitidaException;

/**
 * Define a habilidade especial de voo
 * (utilizada pelo modelo Falcão e Falcão Orbital).
 *
 * @author Bernardo Peccini de Andrade
 */

public interface Voador {
    void voar() throws AtividadeNaoPermitidaException;
}
