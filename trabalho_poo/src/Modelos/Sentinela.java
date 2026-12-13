package Modelos;

/**
 * Representa o modelo de androide Sentinela, voltado para vigilância noturna
 * com baixo consumo de energia e lubrificação.
 *
 * @author Bernardo Peccini de Andrade
 */
public class Sentinela extends Androide {
    public Sentinela(String nome,int idade, int experiencia, int bateria,int lubrificacao, int estabilidade, int nivel) {
        super(nome,idade, experiencia, bateria,lubrificacao,estabilidade, nivel);
    }
    
    @Override
    public String getCodigoModelo() {
        return "SENTINELA";
    }

    @Override
    protected void treinarNoCircuito(int modificador) {
        alterarBateria(-(10 + modificador));
        alterarLubrificacao(-(10 + modificador));
        addExp(25 - modificador);
    }

    @Override
    protected void mapearSetor(int modificador) {
        alterarBateria(-(5 + modificador));
        alterarLubrificacao(-(5 + modificador));
        alterarEstabilidade(5);
        addExp(15 - modificador);
    }

    @Override
    protected void executarDiagnostico(int modificador) {
        alterarBateria(-(5 + modificador));
        alterarLubrificacao(-(5 + modificador));
        alterarEstabilidade(15);
    }

    @Override
    protected void recarregar() {
        alterarBateria(20);
    }

    @Override
    protected void disputarCompRobotica(int modificador) {
        alterarBateria(-(15 + modificador));
        alterarLubrificacao(-(15 + modificador));
        alterarEstabilidade(5);
        addExp(50 - modificador);
    }

    @Override
    protected void atualizarFirmware() {
        alterarLubrificacao(5);
    }

    @Override
    public void danificarAndroide() {
        alterarBateria(-2);
        alterarLubrificacao(-2);
        alterarEstabilidade(-2);
    }
}
