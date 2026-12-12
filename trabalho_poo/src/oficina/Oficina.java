package oficina;

import excecoes.AndroideInvalidoException;

import java.util.HashSet;
import java.util.Set;
import Modelos.Androide;

public class Oficina {
    private int unitempo=0;
    private int turno=0;
    private HashSet<Androide> androidesCadastrados = new HashSet<>();


    public void passarTempo(){
        if(unitempo==5){
            unitempo=0;
            turno+=1;
        }

        unitempo++;
    }

    public void telaInicial(){
        System.out.println(">_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_<" +
                           "|  1.Cadastrar Androide                  2.Listar Androides Cadastrados  |"+
                           "|  3.Remover Androide                    4.Estatisticas                  |"+
                           "|  5.Exportar e importas arquivos CSV    6.Encerrar Sistema              |"+
                           ">_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_-_<");
    }
}
