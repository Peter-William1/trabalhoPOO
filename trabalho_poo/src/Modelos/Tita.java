package Modelos;

import HabilidadesEspeciais.AutoReparavel;
import excecoes.AtividadeNaoPermitidaException;

/**
 * Representa o modelo de androide Titã, unidade industrial de carga pesada
 * equipada com auto-reparo e maior exigência de lubrificação.
 *
 * @author Bernardo Peccini de Andrade
 */
public class Tita extends Androide implements AutoReparavel {
    public Tita(String nome,int idade, int experiencia, int bateria,int lubrificacao, int estabilidade,int nivel) {
        super(nome,idade, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }

    @Override
    public void executarAutoReparo() throws AtividadeNaoPermitidaException {
        if (!verificaAtivo()) {
            throw new AtividadeNaoPermitidaException(getNome(), "Auto-reparo", "androide desativado.");
        }
        alterarLubrificacao(30);
        registrarAtividade();
    }
    
    @Override
    public String getCodigoModelo() {
        return "TITA";
    }

    @Override
    protected void treinarNoCircuito(int modificador) {
        alterarBateria(-(15 + modificador));
        alterarLubrificacao(-(25 + modificador));
        addExp(40 - modificador);
    }

    @Override
    protected void mapearSetor(int modificador) {
        alterarBateria(-(10 + modificador));
        alterarLubrificacao(-(15 + modificador));
        alterarEstabilidade(-(5 + modificador));
        addExp(25 - modificador);
    }

    @Override
    protected void executarDiagnostico(int modificador) {
        alterarBateria(-(5 + modificador));
        alterarLubrificacao(-(10 + modificador));
        alterarEstabilidade(15);
    }

    @Override
    protected void recarregar() {
        alterarBateria(20);
    }

    @Override
    protected void disputarCompRobotica(int modificador) {
        alterarBateria(-(20 + modificador));
        alterarLubrificacao(-(25 + modificador));
        alterarEstabilidade(-(10 + modificador));
        addExp(65 - modificador);
    }

    @Override
    protected void atualizarFirmware() {
        alterarBateria(5);
    }

    @Override
    public void danificarAndroide() {
        alterarBateria(-3);
        alterarLubrificacao(-6);
        alterarEstabilidade(-1);
    }
}
