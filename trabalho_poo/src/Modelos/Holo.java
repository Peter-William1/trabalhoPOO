package Modelos;

import HabilidadesEspeciais.Holografico;
import excecoes.AtividadeNaoPermitidaException;

/**
 * Representa o modelo de androide Holo, voltado para recepção com projetor
 * holográfico e rápida recuperação de estabilidade.
 *
 * @author Bernardo Peccini de Andrade
 */
public class Holo extends Androide implements Holografico {

    public Holo(String nome, int idade, int experiencia, int bateria, int lubrificacao, int estabilidade, int nivel) {
        super(nome, idade, experiencia, bateria, lubrificacao, estabilidade, nivel);
    }

    @Override
    public void projetarHolograma() throws AtividadeNaoPermitidaException {
        if (!verificaAtivo()) {
            throw new AtividadeNaoPermitidaException(getNome(), "Projetar Holograma", "androide desativado.");
        }
        alterarEstabilidade(10);
        registrarAtividade();
    }

    @Override
    public String getCodigoModelo() {
        return "HOLO";
    }

    @Override
    protected void treinarNoCircuito(int modificador) {
        alterarBateria(-(25 + modificador));
        alterarLubrificacao(-(10 + modificador));
        addExp(35 - modificador);
    }

    @Override
    protected void mapearSetor(int modificador) {
        alterarBateria(-(20 + modificador));
        alterarLubrificacao(-(5 + modificador));
        alterarEstabilidade(10);
        addExp(20 - modificador);
    }

    @Override
    protected void executarDiagnostico(int modificador) {
        alterarBateria(-(10 + modificador));
        alterarLubrificacao(-(5 + modificador));
        alterarEstabilidade(35);
    }

    @Override
    protected void recarregar() {
        alterarBateria(40);
    }

    @Override
    protected void disputarCompRobotica(int modificador) {
        alterarBateria(-(35 + modificador));
        alterarLubrificacao(-(15 + modificador));
        alterarEstabilidade(15);
        addExp(55 - modificador);
    }

    @Override
    protected void atualizarFirmware() {
        alterarEstabilidade(5);
    }

    @Override
    public void danificarAndroide() {
        alterarBateria(-8);
        alterarLubrificacao(-2);
        alterarEstabilidade(-3);
    }
}
