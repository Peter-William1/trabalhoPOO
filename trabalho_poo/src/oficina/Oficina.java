package oficina;

import Modelos.Falcao;
import excecoes.AndroideInvalidoException;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import Modelos.*;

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

    public void cadastrarAndroide(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("Digite o nome do Androide:");
        String nome = leitor.nextLine();

        System.out.println("Digite a idade do Androide:");
        int idade = Integer.parseInt(leitor.nextLine());



        System.out.println("Qual o modelo do Androide?");
        System.out.println("1.Falcão 2.Holo 3.Sentinela 4.Nautilus 5.Titã");
        String modelo = leitor.nextLine();

        Androide androide = switch (modelo) {
            case "1" -> new Falcao(nome, idade,0,80,80,80,0);
            case "2" -> new Holo(nome, idade,0,80,80,80,0);
            case "3" -> new Sentinela(nome, idade,0,80,80,80,0);
            case "4" -> new Nautilus(nome, idade,0,80,80,80,0);
            case "5" -> new Tita(nome, idade,0,80,80,80,0);
            default -> throw new IllegalArgumentException("Modelo inválido: " + modelo);
        };

        androidesCadastrados.add(androide);
        System.out.println("Seu androide foi cadastrado com sucesso!");

    }
}
