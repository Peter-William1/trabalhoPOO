package oficina;

/*
 * Centraliza os templates de menus, mensagens de validação e representações
 * visuais em arte ASCII exibidas na interface textual da oficina. Fornece
 * constantes estáticas para telas fixas e métodos utilitários para montar
 * dinamicamente os menus do androide selecionado conforme seu nome e modelo.
 *
 * @author Peter William Borges e Silva
 * @author Pedro Henrique Gonçalves Borgerth
 */
 
public class Telas {
    private Telas(){}

    public final static String INICIAL = """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
            |         BEM VINDO A OFICINA!          |
            |                                       |
            | Selecione uma opção abaixo:           |
            |                                       |
            | 1.Sistema            2.Seu Androide   |
            | 0.Encerrar                            |
            |                                       |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
            
            """;
    public final static String INICIALER0 = """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
            |         BEM VINDO A OFICINA!          |
            |                                       |
            | Voce selecionou uma opçao invalida!   | 
            | Selecione novamente:                  |
            |                                       |
            | 1.Sistema            2.Seu Androide   |
            | 0.Encerrar                            |
            |                                       |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_
            
            """;

    public final static String SISTEMA = """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            |                SISTEMA                                             |
            |                                                                    |
            | Selecione uma opção abaixo:                                        |
            |                                                                    |
            | 1.Cadastrar Androide          2.Listar Androides                   |
            | 3.Estatisticas                4.Exportar e importar arquivos CSV   |
            | 5.Repor Almoxarifado          6.Voltar a tela Inicial              |
            | 0.Encerrar Sistema                                                 |
            |                                                                    |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """;

    public final static String SISTEMAER0 = """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            |                SISTEMA                                             |
            |                                                                    |
            | Voce selecionou uma opçao invalida! Selecione novamente:           |
            |                                                                    |
            | 1.Cadastrar Androide          2.Listar Androides                   |
            | 3.Estatisticas                4.Exportar e importar arquivos CSV   |
            | 5.Repor Almoxarifado          6.Voltar a tela Inicial              |
            | 0.Encerrar Sistema                                                 |
            |                                                                    |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """;

    public final static String ANDROIDEER1 = """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            |         NAO EXISTE NENHUM ANDROIDE!          |
            |                                              |
            |                                              | 
            | Selecione uma opção abaixo:                  |
            |                                              |
            | 1.Cadastrar          2.Voltar a tela Inicial |
            | 0.Encerrar Sistema                           |
            |                                              |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """;

    public final static String ANDROIDEER1EX0 = """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            |         NAO EXISTE NENHUM ANDROIDE!          |
            |                                              |
            |                                              | 
            | Voce selecionou uma opçao invalida!          |
            | Selecione novamente:                         |
            |                                              |
            | 1.Cadastrar          2.Voltar a tela Inicial |
            | 0.Encerrar Sistema                           |
            |                                              |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """;

    public static String ConstruirTelaAndroide (String nome){
            String tela;
			
            tela = String.format( """
            
            
            
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
                            ANDROIDE SELECIONADO: %s                
            |                                                      |
            |                                                      | 
            | Selecione uma opção abaixo:                          |
            |                                                      |
            | 1.Treinar no Circuito         2.Mapear Setor         |
            | 3.Executar Diagnóstico        4.Lubrificar           |
            | 5.Deletar Androide            6.Voltar a tela Inicial| 
            | 7.Exibir Informações          8.Exibir Estado Atual  |
            | 9.Recarregar                 10.Disputar Competição   |
            | 11.Usar Habilidade Especial  12.Trocar Androide       |
            | 0.Encerrar Sistema                                   |
            |                                                      |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """,nome);

            return tela;
    }
	
	public static String ConstruirTelaAndroide (String nome, String codigoModelo){
        String tela;

        tela = String.format( construirTipoAndroid(codigoModelo) + """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
                            ANDROIDE SELECIONADO: %s                     
            |                                                      |
            |                                                      | 
            | Voce selecionou uma opçao invalida!                  |
            | Selecione novamente:                                 |
            |                                                      |
            | 1.Treinar no Circuito         2.Mapear Setor         |
            | 3.Executar Diagnóstico        4.Lubrificar           |
            | 5.Deletar Androide            6.Voltar a tela Inicial| 
            | 7.Exibir Informações          8.Exibir Estado Atual  |
            | 9.Recarregar                 10.Disputar Competição   |
            | 11.Usar Habilidade Especial  12.Trocar Androide       |
            | 0.Encerrar Sistema                                   |
            |                                                      |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """,nome);

        return tela;
    }
    
    public static String ConstruirTelaAndroideEr0 (String nome){
        String tela;

        tela = String.format( """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
                            ANDROIDE SELECIONADO: %s                     
            |                                                      |
            |                                                      | 
            | Voce selecionou uma opçao invalida!                  |
            | Selecione novamente:                                 |
            |                                                      |
            | 1.Treinar no Circuito         2.Mapear Setor         |
            | 3.Executar Diagnóstico        4.Lubrificar           |
            | 5.Deletar Androide            6.Voltar a tela Inicial| 
            | 7.Exibir Informações          8.Exibir Estado Atual  |
            | 9.Recarregar                 10.Disputar Competição   |
            | 11.Usar Habilidade Especial  12.Trocar Androide       |
            | 0.Encerrar Sistema                                   |
            |                                                      |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """,nome);

        return tela;
    }
    
    public static String ConstruirTelaAndroideEr0 (String nome, String codigoModelo){
        String tela;

        tela = String.format( construirTipoAndroid(codigoModelo) + """
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
                            ANDROIDE SELECIONADO: %s                     
            |                                                      |
            |                                                      | 
            | Voce selecionou uma opçao invalida!                  |
            | Selecione novamente:                                 |
            |                                                      |
            | 1.Treinar no Circuito         2.Mapear Setor         |
            | 3.Executar Diagnóstico        4.Lubrificar           |
            | 5.Deletar Androide            6.Voltar a tela Inicial| 
            | 7.Exibir Informações          8.Exibir Estado Atual  |
            | 9.Recarregar                 10.Disputar Competição   |
            | 11.Usar Habilidade Especial  12.Trocar Androide       |
            | 0.Encerrar Sistema                                   |
            |                                                      |
            _-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-
            
            """,nome);

        return tela;
    }
    
    
    public static String construirTipoAndroid(String codigoModelo) {
		if (codigoModelo == null) {
			return "";
		}

		return switch (codigoModelo) {
			case "FALCAO" -> """
                --------------------------------------------------------
                                       _.---._                          
                                    .-'  (O)  '-.                       
                              _..--'   _.-'-._   '--.._                 
                          _.-'  _..--'' [===] ''--.._  '-._             
                       .-'  _.-'   ___ /|   |\\ ___   '-._  '-.          
                      /  .-'   _.-'   | |===| |   '-._   '-.  \\         
                     /.-'   .-'       |_|===|_|       '-.   '-.\\        
                    /'    .'          / /   \\ \\          '.    '\\       
                                     / /     \\ \\                        
                                    ^ ^       ^ ^                       
                """;
			case "FALCAO_ORBITAL" -> """
                --------------------------------------------------------
                                      .=.                               
                                 .---( o )---.                          
                           [===]|   .-' '-.   |[===]                    
                           [===]|  (  (+)  )  |[===]                    
                                 '-. '-.-' .-'                          
                                   /|  |  |\\                            
                                  '  / | \\  '                           
                                    *  *  *                             
                """;
			case "HOLO" -> """
                --------------------------------------------------------
                                      .-------.                         
                                    _/ [=====] \\_                       
                                 .-' \\  '---'  / '-.                    
                                /  .-'|  |#|  |'-.  \\                   
                               |  /   | /|#|\\ |   \\  |                  
                               | |    |/ |#| \\|    | |                  
                               (O)    '  | |  '    (O)                  
                                        /   \\                           
                                       [__] [__]                        
                """;
			case "NAUTILUS" -> """
                --------------------------------------------------------
                                         _||_                           
                                        |____|                          
                                     .---'  '---.                       
                                   .'  () () ()  '.                     
                                 .'________________'.                   
                                /                    \\                  
                               |   (O)    (O)    (O)  |                 
                                \\____________________/                  
                                  '-.____________.-'                    
                                      |________|                        
                """;
			case "SENTINELA" -> """
                --------------------------------------------------------
                                         .|.                            
                                      .-'---'-.                         
                      .-------.     .'  _[O]_  '.     .-------.         
                     [|=======|]===(   / === \\   )===[|=======|]        
                     [|=======|]===(  | ((+)) |  )===[|=======|]        
                      '-------'     '. \\ === / .'     '-------'         
                                      '-.___.-'                         
                                      /|  |  |\\                         
                                     '  / | \\  '                        
                                       *  *  *                          
                """;
			case "TITA" -> """
                --------------------------------------------------------
                                   .-------------.                      
                                .-'|   [=====]   |'-.                   
                              .'   |  |  (O)  |  |   '.                 
                             /  _  |  '-------'  |  _  \\                
                            |  | | |  /=======\\  | | |  |               
                            |  |_| | |  ((#))  | | |_|  |               
                             \\___/ |  \\=======/  | \\___/                
                                   |___|  |  |___|                      
                                   |   |  |  |   |                      
                                  [=====]   [=====]                     
                """;
			default -> "";
		};
	}
}
