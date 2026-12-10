package HabilidadesEspeciais;

import excecoes.AtividadeNaoPermitidaException;

/**
 * Define a habilidade especial de projeção holográfica 
 * (utilizada pelo modelo Holo).
 *
 * @author Bernardo Peccini de Andrade
 */

public interface Holografico {
    void projetarHolograma() throws AtividadeNaoPermitidaException;
}
