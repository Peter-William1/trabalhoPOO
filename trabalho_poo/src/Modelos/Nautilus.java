package Modelos;

import HabilidadesEspeciais.Submersivel;
import excecoes.AtividadeNaoPermitidaException;

/**
 * Representa o modelo de androide Nautilus, especializado em pesquisa submarina
 * e equipado com a habilidade especial de submersão.
 *
 * @author Bernardo Peccini de Andrade
 */
public class Nautilus extends Androide implements Submersivel {

    public Nautilus(String nome, int idade, int experiencia, int bateria, int lubrificacao, int estabilidade, int nivel) {
        super(nome, idade, experiencia, bateria, lubrificacao, estabilidade, nivel);
    }

    public String getCodigoModelo() {
        return "NAUTILUS";
    }

    @Override
    public void treinarNoCircuito(int modificador) {
        alterarBateria(-(15 + modificador));
        alterarLubrificacao(-(15 + modificador));
        addExp(35 - modificador);
    }

    @Override
    public void mapearSetor(int modificador) {
        alterarBateria(-(10 + modificador));
        alterarLubrificacao(-(10 + modificador));
        alterarEstabilidade(5);
        addExp(20 - modificador);
    }

    @Override
    public void executarDiagnostico(int modificador) {
        alterarBateria(-(10 + modificador));
        alterarLubrificacao(-(5 + modificador));
        alterarEstabilidade(25);
    }

    @Override
    public void recarregar() {
        alterarBateria(35);
    }

    @Override
    public void disputarCompRobotica(int modificador) {
        alterarBateria(-(20 + modificador));
        alterarLubrificacao(-(20 + modificador));
        alterarEstabilidade(10);
        addExp(60 - modificador);
    }

    @Override
    public void atualizarFirmware() {
        alterarBateria(3);
        alterarEstabilidade(3);
    }

    @Override
    public void danificarAndroide() {
        alterarBateria(-4);
        alterarLubrificacao(-3);
        alterarEstabilidade(-2);
    }

    @Override
    public void submergir() throws AtividadeNaoPermitidaException {
        if (!verificaAtivo()) {
            throw new AtividadeNaoPermitidaException(getNome(), "Submergir", "androide desativado.");
        }
        alterarEstabilidade(10);
        registrarAtividade();
    }
}
