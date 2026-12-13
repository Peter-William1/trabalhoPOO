package Modelos;

import HabilidadesEspeciais.Voador;
import excecoes.AtividadeNaoPermitidaException;

/**
 * Representa o modelo de androide Falcão, equipado com propulsores para voo
 * e alta capacidade de aprendizado.
 *
 * @author Bernardo Peccini de Andrade
 */
public class Falcao extends Androide implements Voador {

    public Falcao(String nome, int idade, int experiencia, int bateria, int lubrificacao, int estabilidade, int nivel) {
        super(nome, idade, experiencia, bateria, lubrificacao, estabilidade, nivel);
    }

    @Override
    public void voar() throws AtividadeNaoPermitidaException {
        if (!verificaAtivo()) {
            throw new AtividadeNaoPermitidaException(getNome(), "Voar", "androide desativado.");
        }
        alterarEstabilidade(10);
        registrarAtividade();
    }

    @Override
    public String getCodigoModelo() {
        return "FALCAO";
    }

    @Override
    protected void treinarNoCircuito(int modificador) {
        alterarBateria(-(25 + modificador));
        alterarLubrificacao(-(15 + modificador));
        addExp(45 - modificador);
    }

    @Override
    protected void mapearSetor(int modificador) {
        alterarBateria(-(15 + modificador));
        alterarLubrificacao(-(10 + modificador));
        alterarEstabilidade(5);
        addExp(25 - modificador);
    }

    @Override
    protected void executarDiagnostico(int modificador) {
        alterarBateria(-(10 + modificador));
        alterarLubrificacao(-(5 + modificador));
        alterarEstabilidade(20);
    }

    @Override
    protected void recarregar() {
        alterarBateria(30);
    }

    @Override
    protected void disputarCompRobotica(int modificador) {
        alterarBateria(-(30 + modificador));
        alterarLubrificacao(-(20 + modificador));
        alterarEstabilidade(10);
        addExp(70 - modificador);
    }

    @Override
    protected void atualizarFirmware() {
        alterarBateria(5);
    }

    @Override
    public void danificarAndroide() {
        alterarBateria(-5);
        alterarLubrificacao(-4);
        alterarEstabilidade(-2);
    }
}
