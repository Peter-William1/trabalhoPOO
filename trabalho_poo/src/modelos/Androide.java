package modelos;

import almoxarifado.Almoxarifado;
import almoxarifado.Insumos;
import comportamentos.*;
import excecoes.AlmoxarifadoException;
import java.util.Objects;

/**
 * Classe abstrata base que representa um androide da oficina, concentrando
 * atributos de estado, limites, progressão de nível e validação das atividades.
 *
 * @author Peter William Borges e Silva
 */
public abstract class Androide {
    private String nome;
    private int idade;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;
    private int integridade;
    private int nivel;
    private Boolean ativo=false;


    private Boolean podeRecarregar=true;
    private Boolean podeDisputar=true;
    private Boolean jaDisputou=false;

    public Androide(String nome, int idade, int experiencia, int bateria,int lubrificacao, int estabilidade, int nivel){
        this.nome = nome;
        this.idade = idade;
        this.experiencia=experiencia;
        this.bateria=bateria;
        this.lubrificacao=lubrificacao;
        this.estabilidade = estabilidade;
        atualizaIntegridade();
        this.nivel = nivel;
        this.ativo= verificaAtivo();
    }

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void exibirInformacoes(){
        System.out.println("---INFORMACOES---" +
                "\n Modelo: " + getCodigoModelo() +
                "\n Nome: " + this.nome +
                "\n Idade: " + this.idade +
                "\n Nível: " + this.nivel +
                "\n Porcentagem da bateria: " + this.bateria +
                "\n EXP: " + this.experiencia +
                "\n Lubrificação: " + this.lubrificacao +
                "\n Estabilidade: " + this.estabilidade +
                "\n Integridade: " + this.integridade);


    }

    public void exibirEstadoAtual(){
        System.out.println("Integridade: " + ComportInt.verificaEstado(this.integridade)
                        + "\n Bateria: " + ComportBat.verificaEstado(this.bateria)
                        + "\n Lubrificação: " + ComportLub.verificaEstado(this.lubrificacao)
                        + "\n Estabilidade:" + ComportEst.verificaEstado(this.estabilidade)

        );
    }

    protected void addExp(int qntd){
        if (qntd <= 0) {
            return;
        }
        this.experiencia += qntd;

        while (this.experiencia >= 100 && this.nivel < 99) {
            this.nivel += 1;
            this.experiencia -= 100;
            atualizarFirmware();
            if (this.nivel % 15 == 0) {
                this.jaDisputou = false;
                this.podeDisputar = true;
            }
        }
        if (this.nivel == 99 && this.experiencia > 99) {
            this.experiencia = 99;
        }
    }

    protected void atualizarFirmware(){}

    public void atualizaIntegridade(){
        if (this.bateria == 0){
            this.integridade = 0;
        }
        else if (this.estabilidade == 0){
            this.integridade = 0;
        }
        else if (this.lubrificacao == 0){
            this.integridade = 0;
        }
        else{
            this.integridade=(this.bateria+this.lubrificacao+this.estabilidade)/3;
        }
    }

    public Boolean verificaAtivo(){
        if(this.integridade == 0){
            this.ativo = false;
            return false;
        }
        this.ativo = true;
        return true;
    }

    protected void recarregar(){}

    public boolean verificaRecarregar(){
        if(verificaAtivo()){
            if (!this.podeRecarregar){
                System.out.println("Recarga recente! Realize outra ação antes de recarregar!");
            }else if(this.bateria >=90){
                System.out.println("Bateria com carga acima de 90%!");
            }else {
                recarregar();
                this.podeRecarregar = false;
                return true;
            }
        }else{
            System.out.println("Androide Desativado!");
        }
        return false;
    }


    protected void treinarNoCircuito(int modificador){}

    public boolean verificaTreinar(){
        if (verificaAtivo()){
            if (this.integridade <= 40 ){
                System.out.println("Integridade insuficiente para realizar essa ação!");
            }else if (this.bateria < 20 ){
                System.out.println("Bateria insuficiente para realizar essa ação!");
            }else if (lubrificacao <20) {
                System.out.println("Lubrificação insuficiente para realizar essa ação!");
            }else{
                int modificador = ModificadorNivel.getModificador(this.nivel).getValor();
                treinarNoCircuito(modificador);
                this.podeRecarregar = true;
                return true;
            }
        }else{
            System.out.println("Androide Desativado!");
        }
        return false;
    }


    protected void mapearSetor(int modificador){}

    public boolean verificaMapear(){
        if (verificaAtivo()){
            if (this.integridade <= 20){
                System.out.println("Integridade insuficiente para realizar essa ação!");
            }else if (this.bateria < 15){
                System.out.println("Bateria insuficiente para realizar essa ação!");
            }else if (this.lubrificacao < 15){
                System.out.println("Lubrificação insuficiente para realizar essa ação!");
            }else {
                int modificador = ModificadorNivel.getModificador(this.nivel).getValor();
                mapearSetor(modificador);
                this.podeRecarregar = true;
                return true;
            }
        }else{
            System.out.println("Androide Desativado!");
        }
        return false;
    }

    protected void executarDiagnostico(int modificador){}

    public boolean verificaDiagnostico(){
        if (verificaAtivo()){
            if (this.integridade <= 20){
                System.out.println("Integridade insuficiente para realizar essa ação!");
            }else if (this.bateria < 50){
                System.out.println("Bateria insuficiente para realizar essa ação!");
            }else if (this.lubrificacao < 50){
                System.out.println("Lubrificação insuficiente para realizar essa ação!");
            }else {
                int modificador = ModificadorNivel.getModificador(this.nivel).getValor();
                executarDiagnostico(modificador);
                this.podeRecarregar = true;
                return true;
            }
        }else{
            System.out.println("Androide Desativado!");
        }
        return false;
    }

    public void atualizaPodeDisputar(){
        if (this.nivel > 0 && (this.nivel%15)==0 && jaDisputou == true){
            this.podeDisputar=false;
        }
    }

    protected void disputarCompRobotica(int modificador){}

    public boolean verDisputaRob(){
        atualizaPodeDisputar();

        if (verificaAtivo()){
            if(!this.podeDisputar){
                System.out.println("Você ja disputou nessa categoria!");
            }else if(this.integridade <=40){
                System.out.println("integridade insuficiente para realizar esta ação!");
            }else if(this.bateria <50){
                System.out.println("Bateria insuficiente para realizar esta ação!");
            }else if(this.lubrificacao <50){
                System.out.println("Lubrificação insuficiente para realizar esta ação!");
            }else if(this.nivel > 0 && (this.nivel%15)==0){
                int modificador = ModificadorNivel.getModificador(this.nivel).getValor();
                disputarCompRobotica(modificador);
                this.jaDisputou=true;
                this.podeRecarregar = true;
                return true;
            }else{
                System.out.println("Nível precisa ser múltiplo de 15 e maior que zero para disputar!");
            }
        }else{
            System.out.println("Androide Desativado!");
        }
        return false;
    }

    protected void lubrificar(){}

    public boolean verLubrificar(){
        if(verificaAtivo()){
            if(this.lubrificacao >= 90){
                System.out.println("Lubrificação acima de 90%!");

            }else{
                lubrificar();
                this.podeRecarregar = true;
                return true;
            }
        }else{
            System.out.println("Androide Desativado!");
        }
        return false;
    }

    public boolean verLubrificar(Insumos insumo, Almoxarifado almoxarifado) {
        if (!verificaAtivo()) {
            System.out.println("Androide Desativado!");
            return false;
        }
        if (this.lubrificacao >= 90) {
            System.out.println("Lubrificação já está em 90 ou mais!");
            return false;
        }
        try {
            int ganho = almoxarifado.retirarParaModelo(insumo, getCodigoModelo());
            alterarLubrificacao(ganho);
            this.podeRecarregar = true;
            return true;
        } catch (AlmoxarifadoException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public void danificarAndroide(){}

    public String getCodigoModelo() {
        return getClass().getSimpleName().toUpperCase();
    }

    protected void alterarBateria(int delta) {
        this.bateria = limitar(this.bateria + delta);
        recalcularEstado();
    }

    protected void alterarLubrificacao(int delta) {
        this.lubrificacao = limitar(this.lubrificacao + delta);
        recalcularEstado();
    }

    protected void alterarEstabilidade(int delta) {
        this.estabilidade = limitar(this.estabilidade + delta);
        recalcularEstado();
    }

    protected void registrarAtividade() {
        this.podeRecarregar = true;
    }

    private int limitar(int valor) {
        return Math.max(0, Math.min(99, valor));
    }

    private void recalcularEstado() {
        atualizaIntegridade();
        this.ativo = verificaAtivo();
    }

    public String paraCSV() {
        return getCodigoModelo() + ";"
                + this.nome + ";"
                + this.idade + ";"
                + this.nivel + ";"
                + this.experiencia + ";"
                + this.bateria + ";"
                + this.lubrificacao + ";"
                + this.estabilidade;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Androide outro = (Androide) obj;
        return this.idade == outro.idade
                && this.nivel == outro.nivel
                && this.experiencia == outro.experiencia
                && this.bateria == outro.bateria
                && this.lubrificacao == outro.lubrificacao
                && this.estabilidade == outro.estabilidade
                && Objects.equals(this.nome, outro.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                getCodigoModelo(),
                this.nome,
                this.idade,
                this.nivel,
                this.experiencia,
                this.bateria,
                this.lubrificacao,
                this.estabilidade);
    }

}

