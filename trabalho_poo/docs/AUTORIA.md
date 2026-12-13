# Autoria do grupo 202535031-202565009AC-202565083AC
## Peter William Borges e Silva (202535031)
- Classes e pacotes: modelos.Androide, comportamentos.ComportBat, comportamentos.ComportEst, comportamentos.ComportLub, comportamentos.ComportInt, comportamentos.ModificadorNivel, oficina.Oficina, oficina.Telas
- Diagrama UML: Androide, ComportBat, ComportEst, ComportLub, ComportInt, Oficina, Telas
- ADRs-Autor: 0003-passagem-do-tempo, 0007-oficina
- ADRs-Revisor: 
- Funcionalidades: 
## Bernardo Peccini de Andrade (202565009AC)
- Classes e pacotes: ...
- Diagrama UML: ...
- ADRs: ...
- ADRs-Revisor: 
- Funcionalidades: ...
## Pedro Henrique Gonçalves Borgerth (202565083AC)
- Classes e pacotes: entradaesaidacsv.LeitorCSV, entradaesaidacsv.SaidaArquivosCSV, excecoes.AlmoxarifadoException, excecoes.AndroideInvalidoException, excecoes.ArquivoException, excecoes.AtividadeNaoPermitidaException, oficina.Telas
- Diagrama UML: ...
- ADRs-Autor: 0004-leitura-validacao-csv, 0005-hierarquia-exececoes-dominio, 0008-exportação-arquivos-csv
- ADRs-Revisor: 
- Funcionalidades: 
    oficina.Telas: construirTipoAndroid, 
    excecoes.AtividadeNaoPermitidaException: AtividadeNaoPermitidaException
    excecoes.ArquivoException: ArquivoException
    excecoes.AndroideInvalidoException: AndroideInvalidoException
    excecoes.AlmoxarifadoException: AlmoxarifadoException
    entradaesaidacsv.SaidaArquivosCSV: exportarCSV, prepararCaminho, calculaCaminhoArquivo
    entradaesaidacsv.LeitorCSV: lerArquivo, validarLinha, 
                                    
    
