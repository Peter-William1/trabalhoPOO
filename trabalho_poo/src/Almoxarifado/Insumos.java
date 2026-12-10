package Almoxarifado;

import excecoes.AlmoxarifadoException;
import java.util.Set;

/**
 * Representa os tipos fixos de insumos disponíveis no almoxarifado da oficina,
 * com seu ganho de lubrificação e os modelos de androide compatíveis.
 *
 * @author Bernardo Peccini de Andrade
 */
public enum Insumos {
    OLEO_SINTETICO("Óleo Sintético Leve", 20, Set.of("FALCAO", "SENTINELA")),
    OLEO_AVIACAO("Óleo de Aviação", 35, Set.of("FALCAO", "FALCAO_ORBITAL")),
    LUBRIFICANTE_GRAFITE("Lubrificante de Grafite", 20, Set.of("HOLO", "FALCAO_ORBITAL")),
    OLEO_SILICONE("Óleo de Silicone", 35, Set.of("HOLO", "NAUTILUS")),
    GRAXA_LITIO("Graxa de Lítio", 20, Set.of("SENTINELA", "TITA")),
    GRAXA_ALTA_PRESSAO("Graxa de Alta Pressão", 35, Set.of("TITA", "NAUTILUS")),
    KIT_MANUTENCAO("Kit de Manutenção Completo", 50,
            Set.of("FALCAO", "FALCAO_ORBITAL", "HOLO", "SENTINELA", "NAUTILUS", "TITA"));

    private final String descricao;
    private final int ganhoLubrificacao;
    private final Set<String> modelosCompativeis;

    Insumos(String descricao, int ganhoLubrificacao, Set<String> modelosCompativeis) {
        this.descricao = descricao;
        this.ganhoLubrificacao = ganhoLubrificacao;
        this.modelosCompativeis = modelosCompativeis;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getGanhoLubrificacao() {
        return ganhoLubrificacao;
    }

    public Set<String> getModelosCompativeis() {
        return modelosCompativeis;
    }

    public boolean ehCompativelCom(String codigoModelo) {
        if (codigoModelo == null) {
            return false;
        }
        return modelosCompativeis.contains(codigoModelo.trim().toUpperCase());
    }

    public static Insumos fromCodigo(String codigo) throws AlmoxarifadoException {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new AlmoxarifadoException("Código de insumo vazio ou nulo.");
        }
        String normalizado = codigo.trim().toUpperCase();
        try {
            return valueOf(normalizado);
        } catch (IllegalArgumentException e) {
            throw new AlmoxarifadoException(normalizado, "insumo desconhecido.");
        }
    }

    @Override
    public String toString() {
        return descricao;
    }
}
