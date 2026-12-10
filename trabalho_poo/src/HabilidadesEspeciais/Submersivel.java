package HabilidadesEspeciais;

import excecoes.AtividadeNaoPermitidaException;

/**
 * Define a habilidade especial de submersão
 * (utilizada pelo modelo Nautilus).
 *
 * @author Bernardo Peccini de Andrade
 */

public interface Submersivel {
    void submergir() throws AtividadeNaoPermitidaException;
}
