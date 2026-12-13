package Modelos;

import HabilidadesEspeciais.Autodidata;
import excecoes.AtividadeNaoPermitidaException;

/**
 * Representa o modelo raro Falcão Orbital, versão espacial do Falcão
 * equipada também com a habilidade Autodidata.
 *
 * @author Bernardo Peccini de Andrade
 */
public class FalcaoOrbital extends Falcao implements Autodidata {

    private int ultimaFaixaReforco = -1;

    public FalcaoOrbital(String nome, int idade, int experiencia, int bateria, int lubrificacao, int estabilidade, int nivel) {
        super(nome, idade, experiencia, bateria, lubrificacao, estabilidade, nivel);
    }

    @Override
    public String getCodigoModelo() {
        return "FALCAO_ORBITAL";
    }

    @Override
    public void aprenderPorReforco() throws AtividadeNaoPermitidaException {
        if (!verificaAtivo()) {
            throw new AtividadeNaoPermitidaException(getNome(), "Aprender por Reforço", "androide desativado.");
        }
        int faixaAtual = getNivel() / 10;
        if (faixaAtual == this.ultimaFaixaReforco) {
            throw new AtividadeNaoPermitidaException(getNome(), "Aprender por Reforço",
                    "habilidade já utilizada nesta faixa de 10 níveis.");
        }
        this.ultimaFaixaReforco = faixaAtual;
        addExp(40);
        registrarAtividade();
    }
}
