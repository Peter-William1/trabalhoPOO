package entradaesaidacsv;

import excecoes.ArquivoException;
import modelos.Androide;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.Map;

/**
 * Responsável por gerar e exportar arquivos CSV contendo o estado dos androides
 * cadastrados e os indicadores estatísticos da simulação. Cria automaticamente
 * o diretório de saída e utiliza nomenclatura baseada em data, hora e sufixo
 * incremental para evitar a sobrescrita de exportações anteriores, encapsulando
 * falhas de escrita em exceções de domínio.
 *
 * @author Pedro Henrique Gonçalves Borgerth
 */

public class SaidaArquivosCSV{
	
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
	private static final Path PASTA_SAIDA = Path.of("saida");
	
	public SaidaArquivosCSV(){}
	
	public static void exportarCSV(Set<Androide> androides) throws ArquivoException{
		Path caminhoFinal = prepararCaminho("androides");
		
		try	(BufferedWriter escritor = Files.newBufferedWriter(caminhoFinal, StandardCharsets.UTF_8)){
			escritor.write("modelo;nome;idade;nivel;experiencia;bateria;lubrificacao;estabilidade");
			escritor.newLine();
			
			for (Androide a : androides) {
				escritor.write(a.paraCSV());
				escritor.newLine();
			}
        }catch (IOException e) {
			throw new ArquivoException(
				caminhoFinal.toString(),
				"Não foi possível salvar os androides", e);
        }
	}
	
	public static void exportarCSV(Map<String, String> estatisticas) throws ArquivoException{
		Path caminhoFinal = prepararCaminho("estatisticas");
		
		try	(BufferedWriter escritor = Files.newBufferedWriter(caminhoFinal, StandardCharsets.UTF_8)){
			escritor.write("indicador;valor");
			escritor.newLine();
			
			for (Map.Entry<String, String> item : estatisticas.entrySet()) {
                escritor.write(item.getKey() + ";" + item.getValue());
                escritor.newLine();
            }
        }catch (IOException e) {
			throw new ArquivoException(
				caminhoFinal.toString(),
				"Não foi possível salvar as estatísticas", e);
        }
	}
	
	private static Path prepararCaminho(String prefixo) throws ArquivoException {
        try {
            Files.createDirectories(PASTA_SAIDA);
        } catch (IOException e) {
            throw new ArquivoException(
                PASTA_SAIDA.toString(),
                "Não foi possível criar a pasta saida", e);
        }

        String dataNome = LocalDateTime.now().format(FORMATO_DATA);
        String nomePadrao = prefixo + "_" + dataNome;
        return calculaCaminhoArquivo(nomePadrao);
    }
    
	private static Path calculaCaminhoArquivo(String nomePadrao) {
        Path candidato = Path.of(PASTA_SAIDA + "/" + nomePadrao + ".csv");
        int contador = 2;

        while (Files.exists(candidato)) {
            candidato = Path.of(PASTA_SAIDA + "/" + nomePadrao + "_" + contador + ".csv");
            contador++;
        }

        return candidato;
    }
}
