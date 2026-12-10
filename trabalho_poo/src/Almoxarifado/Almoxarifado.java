package Almoxarifado;

import excecoes.AlmoxarifadoException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/**
 * Gerencia o estoque de insumos da oficina, controlando carregamento inicial,
 * retiradas com validação de disponibilidade/compatibilidade e reposição.
 *
 * @author Bernardo Peccini de Andrade
 */
public class Almoxarifado {

    public static final int LIMITE_MINIMO_REPOSICAO = 3;
    public static final int QUANTIDADE_REPOSICAO = 5;

    private final Map<Insumos, Integer> estoque;

    public Almoxarifado() {
        this.estoque = new EnumMap<>(Insumos.class);
        for (Insumos insumo : Insumos.values()) {
            this.estoque.put(insumo, 0);
        }
    }

    public Almoxarifado(Map<Insumos, Integer> estoqueInicial) throws AlmoxarifadoException {
        this();
        if (estoqueInicial == null) {
            throw new AlmoxarifadoException("Mapa de estoque inicial não pode ser nulo.");
        }
        for (Map.Entry<Insumos, Integer> entry : estoqueInicial.entrySet()) {
            Integer quantidade = entry.getValue();
            if (quantidade == null) {
                throw new AlmoxarifadoException("Quantidade nula para o insumo informado.");
            }
            definirQuantidade(entry.getKey(), quantidade);
        }
    }

    public void definirQuantidade(Insumos insumo, int quantidade) throws AlmoxarifadoException {
        validarInsumoNaoNulo(insumo);
        if (quantidade < 0) {
            throw new AlmoxarifadoException(insumo.getDescricao(), "quantidade não pode ser negativa.");
        }
        estoque.put(insumo, quantidade);
    }

    public int getQuantidade(Insumos insumo) throws AlmoxarifadoException {
        validarInsumoNaoNulo(insumo);
        return estoque.getOrDefault(insumo, 0);
    }

    public boolean possuiDisponivel(Insumos insumo) {
        return insumo != null && estoque.getOrDefault(insumo, 0) > 0;
    }

    public Map<Insumos, Integer> getEstoque() {
        return Collections.unmodifiableMap(new EnumMap<>(estoque));
    }

    public void retirar(Insumos insumo) throws AlmoxarifadoException {
        validarInsumoNaoNulo(insumo);
        int atual = estoque.getOrDefault(insumo, 0);
        if (atual <= 0) {
            throw new AlmoxarifadoException(insumo.getDescricao(), "sem unidades disponíveis no almoxarifado.");
        }
        estoque.put(insumo, atual - 1);
    }

    public int retirarParaModelo(Insumos insumo, String codigoModelo) throws AlmoxarifadoException {
        validarInsumoNaoNulo(insumo);
        if (!insumo.ehCompativelCom(codigoModelo)) {
            throw new AlmoxarifadoException(insumo.getDescricao(), "incompatível com o modelo " + codigoModelo + ".");
        }
        retirar(insumo);
        return insumo.getGanhoLubrificacao();
    }

    public void repor() {
        for (Insumos insumo : Insumos.values()) {
            int atual = estoque.getOrDefault(insumo, 0);
            if (atual < LIMITE_MINIMO_REPOSICAO) {
                estoque.put(insumo, atual + QUANTIDADE_REPOSICAO);
            }
        }
    }

    public String gerarResumoEstoque() {
        StringBuilder sb = new StringBuilder("--- ALMOXARIFADO ---");
        for (Insumos insumo : Insumos.values()) {
            sb.append(System.lineSeparator())
              .append(insumo.getDescricao())
              .append(": ")
              .append(estoque.getOrDefault(insumo, 0));
        }
        return sb.toString();
    }

    private void validarInsumoNaoNulo(Insumos insumo) throws AlmoxarifadoException {
        if (insumo == null) {
            throw new AlmoxarifadoException("Insumo não pode ser nulo.");
        }
    }
}
