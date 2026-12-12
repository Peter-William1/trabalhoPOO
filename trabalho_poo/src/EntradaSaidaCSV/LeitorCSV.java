package EntradaSaidaCSV; 

import excecoes.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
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
		private String CAMINHO_ARQUIVO;
		private static int TAMANHO_CABECALHO = 8;
		int numLinha;

		List<String> modelosValidos = new ArrayList<>();
		List<String> insumosValidos = new ArrayList<>();
		
		List<String[]> registrosValidos = new ArrayList<>();
		
	public LeitorCSV(){
		this.numLinha = 0;
		this.modelosValidos = List.of("FALCAO", "FALCAO_ORBITAL", "HOLO", "SENTINELA", "NAUTILUS", "TITA");
		this.insumosValidos = List.of("OLEO_SINTETICO", "OLEO_AVIACAO", "LUBRIFICANTE_GRAFITE", 
		                                  "OLEO_SILICONE", "GRAXA_LITIO", "GRAXA_ALTA_PRESSAO", "KIT_MANUTENCAO");
		
	}
		
	public List<String[]> lerArquivo(String arquivoCSV){
		this.CAMINHO_ARQUIVO = arquivoCSV;
		this.numLinha = 0;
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
					
					validarLinha(colunas, numLinha);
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
                                                    e.getMessage()));
        }
		catch (IOException e){
            System.err.println(new ArquivoException(CAMINHO_ARQUIVO,
                                                    "Não foi possível ler o arquivo",
                                                    e.getMessage()));
		}
		return registrosValidos;
	}
	
	private void validarLinha(String[] colunas, int numLinha) throws ArquivoException{
		//confere se a linha não tem algo faltando
		if (colunas.length != TAMANHO_CABECALHO){
			throw new ArquivoException(this.CAMINHO_ARQUIVO, 
									   "Linha: " + numLinha + "ignorada - Quantidade de colunas inválidas");
		}
		
		//confere se o modelo ou insumo é válido
		String itemAtual = colunas[0].trim(); //trim pula espaços em branco
		if (!modelosValidos.contains(itemAtual) && !insumosValidos.contains(itemAtual)) {
			throw new ArquivoException(this.CAMINHO_ARQUIVO,
				                       "Linha: " + numLinha + " ignorada - Modelo/Insumo inválido");
		}
		
		for (int item = 2; item < colunas.length; item++) {
			try {
				// Converte a String para número
				int valor = Integer.parseInt(colunas[item].trim());

				if (valor < 0) {
					throw new ArquivoException(this.CAMINHO_ARQUIVO, 
						                       "Linha: " + numLinha + " ignorada - valor negativo");
				}
 
				if (valor >= 100) {
					if (item == 2) {continue;} // Pula limite de idade (coluna 2)
					
					throw new ArquivoException(this.CAMINHO_ARQUIVO, 
						                       "Linha: " + numLinha + " ignorada - valor maior que o limite");
				}

			}catch (NumberFormatException e) {
				throw new ArquivoException(this.CAMINHO_ARQUIVO, 
						                   "Linha: " + numLinha + " ignorada - formato do valor inválido",
						                   e.getMessage());
			}
		}
	}
}
