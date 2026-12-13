package EntradaSaidaCSV;

import excecoes.ArquivoException;
import excecoes.TratadorErros;
import oficina.Android;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Set;

public class SaidaArquivosCSV{
	
	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
	private static final Path PASTA_SAIDA = Path.of("../saida");
	
	public SaidaArquivosCSV(){}
	
	public static void exportarCSV(Set<Android> Androides){
		
		try{
			Files.createDirectories(PASTA_SAIDA);
		} catch (IOException e) {
                throw new ArquivoException(
                    PASTA_SAIDA.toString(),
                    "Não foi possível criar a pasta saida", e);
        }
		
		String dataNome = LocalDateTime.now().format(FORMATO_DATA);
		String nomePadrao = "androides" + "_" + dataNome;
		Path caminhoFinal = calculaCaminhoArquivo(nomePadrao);
		
		try	(BufferedWriter escritor = Files.newBufferedWriter(caminhoFinal, StandardCharsets.UTF_8)){
			for (Android a : Androides) {
				escritor.write(a.paraCSV());
				escritor.newLine();
			}
        }catch (IOException e) {
                throw new ArquivoException(
                    caminhoFinal.toString(),
                    "Não foi possível salvar os dados", e);
        }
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
