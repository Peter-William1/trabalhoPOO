package HabilidadesEspeciais;

import excecoes.AtividadeNaoPermitidaException;

/**
 * Define a habilidade especial de aprendizagem solo
 * (utilizada pelo modelo Falcão Orbital).
 *
 * @author Bernardo Peccini de Andrade
 */

public interface Autodidata {
    void aprenderPorReforco() throws AtividadeNaoPermitidaException;
}
