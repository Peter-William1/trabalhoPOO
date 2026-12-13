package entradaesaidacsv;

import excecoes.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Responsável por ler, padronizar e validar linhas de arquivos CSV contendo
 * registros de modelos ou insumos. Ignora linhas em branco ou com erros de
 * formatação (quantidade de colunas, códigos inválidos ou valores fora do
 * limite permitido), registrando os avisos sem interromper a leitura do restante
 * do arquivo.
 *
 * @author Pedro Henrique Gonçalves Borgerth
 */
 
public class LeitorCSV{
		private static final int TAMANHO_ESTOQUE = 2;
    private static final int TAMANHO_FROTA = 8;

		private static final List<String> MODELOS_VALIDOS = List.of(
			"FALCAO", "FALCAO_ORBITAL", "HOLO", "SENTINELA", "NAUTILUS", "TITA");
			
		private static final List<String> INSUMOS_VALIDOS = List.of(
			"OLEO_SINTETICO", "OLEO_AVIACAO", "LUBRIFICANTE_GRAFITE", 
		    "OLEO_SILICONE", "GRAXA_LITIO", "GRAXA_ALTA_PRESSAO", "KIT_MANUTENCAO");
		
	public LeitorCSV(){}
		
	public static List<String[]> lerArquivo(String arquivoCSV){
		String CAMINHO_ARQUIVO = arquivoCSV;
		int numLinha = 0;
		List<String[]> registrosValidos = new ArrayList<>();
		boolean primeiraLinha = true;
		String linha;
		
		try(BufferedReader leitor = Files.newBufferedReader(Path.of(arquivoCSV), StandardCharsets.UTF_8)){
			
			while ((linha = leitor.readLine()) != null) {
				numLinha++;
				//pula primeira linha de cabeçalho
				if(primeiraLinha){
					primeiraLinha = false;
					continue;
				}
				
				if (linha.isBlank()){ // confere se a linha está vazia e pula
					continue;
				}
				try{
					String[] colunas = linha.split(";");//separa as colunas por ";"
					
					for (int i = 0; i < colunas.length; i++) {
						/* Trim tira o espaços do começo e final da string
						 * toUpperCase muda tudo para maiusculo
						 * replaceAll pega todo espaço entre as letras e muda para "_"
						*/
						colunas[i] = colunas[i].trim().toUpperCase().replaceAll("\\s+", "_");
					}
					
					validarLinha(colunas, numLinha, CAMINHO_ARQUIVO);
					registrosValidos.add(colunas);
				}
				catch(ArquivoException e){
					System.err.println(e.getMessage());
				}	
			}
		}
		catch (MalformedInputException e){
			System.err.println(new ArquivoException(CAMINHO_ARQUIVO,
					"Codificação inválida - O arquivo deve estar em UTF-8",
					e));
		}
		catch (IOException e){
			System.err.println("Diretório atual: " + System.getProperty("user.dir"));
			System.err.println("Motivo real: " + e.getClass().getSimpleName() + " - " + e.getMessage());
		}
		return registrosValidos;
	}
	
	private static void validarLinha(String[] colunas, int numLinha, String CAMINHO_ARQUIVO) throws ArquivoException{
		
		//confere se a linha não tem quantidades de colunas validas
		if (colunas.length != TAMANHO_ESTOQUE && colunas.length != TAMANHO_FROTA){
			throw new ArquivoException(
				CAMINHO_ARQUIVO, 
				"Linha: " + numLinha + "ignorada - Quantidade de colunas inválidas");
		}
		
		String itemAtual = colunas[0].trim();
		if (colunas.length == TAMANHO_ESTOQUE) { //confere se o insumo é válido
			if (!INSUMOS_VALIDOS.contains(itemAtual)) {
				throw new ArquivoException(
					CAMINHO_ARQUIVO,
					"Linha: " + numLinha + " ignorada - Modelo/Insumo inválido");
			}
			try {
				int valor = Integer.parseInt(colunas[1].trim()); // Converte a String para número
				
				if (valor < 0) {
					throw new ArquivoException(
						CAMINHO_ARQUIVO, 
						"Linha: " + numLinha + " ignorada - valor negativo");
				}
			}catch (NumberFormatException e) {
				throw new ArquivoException(
					CAMINHO_ARQUIVO,
					"Linha: " + numLinha + " ignorada - formato do valor inválido",
					e);
			}
		}			
		if (colunas.length == TAMANHO_FROTA) { //confere se o modelo é válido
			if (!MODELOS_VALIDOS.contains(itemAtual)) {
				throw new ArquivoException(
					CAMINHO_ARQUIVO,
					"Linha: " + numLinha + " ignorada - Modelo/Insumo inválido");
			}
			
			for (int item = 2; item < colunas.length; item++) {
				try {
					int valor = Integer.parseInt(colunas[item].trim()); // Converte a String para número
					if (valor < 0) {
						throw new ArquivoException(
							CAMINHO_ARQUIVO, 
							"Linha: " + numLinha + " ignorada - valor negativo");
					}
					if (valor >= 100) {
						if (item == 2) {continue;} // Pula limite de idade (coluna 2)
						throw new ArquivoException(
							CAMINHO_ARQUIVO, 
							"Linha: " + numLinha + " ignorada - valor maior que o limite");
					}
				}catch (NumberFormatException e) {
					throw new ArquivoException(
						CAMINHO_ARQUIVO,
						"Linha: " + numLinha + " ignorada - formato do valor inválido",
						e);
				}
			}
		}
	}
}
