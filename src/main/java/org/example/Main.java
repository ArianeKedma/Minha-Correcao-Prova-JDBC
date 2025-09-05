package org.example;


import org.example.dao.*;
import org.example.model.*;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class Main {
    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }
    public static void inicio(){
        boolean sair = false;

        System.out.println("Sistema de Manutenção Industrial");
        System.out.println("1 - Cadastrar Máquina ");
        System.out.println("2 - Cadastrar Técnico ");
        System.out.println("3 - Cadastrar Peça ");
        System.out.println("4 - Criar Ordem de Manutenção ");
        System.out.println("5 - Associar Peças à Ordem ");
        System.out.println("6 - Executar Manutenção ");
        System.out.println("\n0 - Sair ");
        System.out.println("Selecione a operação desejada: ");
        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao){
            case 1 :{
                cadastrarMaquina();
                break;
            }
            case 2 :{
                cadastrarTecnico();
                break;
            }
            case 3 :{
                cadastrarPeca();
                break;
            }
            case 4 :{
                criarOrdemManutencao();
                break;
            }
            case 5:{
                associarPecaOrdem();
                break;
            }
            case 6:{
                executarManutencao();
                break;
            }
            case 0 :{
                sair = true;
                break;
            }
        }

        if(!sair){
            inicio();
        }
    }
    public static void cadastrarMaquina(){

        System.out.println("Digite o nome da maquina");
        String nomeMaquina = SC.nextLine();

        System.out.println("Digite o setor da maquina");
        String nomeSetor = SC.nextLine();

        if(!nomeMaquina.isEmpty() && !nomeSetor.isEmpty()){
            var maquina = new Maquina(nomeMaquina,nomeSetor,"OPERACIONAL");

            var maquinaDao = new MaquinaDAO();
            boolean maquinaExiste = maquinaDao.buscarMaquinaPorSetor(maquina);

            if(!maquinaExiste){
                maquinaDao.inserirMaquina(maquina);
            }else{
                System.out.println("Maquina já cadastrada no setor!");
            }
        }else{
            System.out.println("nome maquina ou setor não informado!");
        }
    }
    public static void cadastrarTecnico(){
        System.out.println("Digite o nome do técnico");
        String nomeTecnico = SC.nextLine();

        System.out.println("Digite o nome da especialidade");
        String especialidadeTecnico = SC.nextLine();

        if(!nomeTecnico.isEmpty() && !especialidadeTecnico.isEmpty()){
            var tecnico = new Tecnico(nomeTecnico,especialidadeTecnico);

            var tecnicoDao = new TecnicoDAO();
            boolean tecnicoExiste = tecnicoDao.buscarTecnicoPorNome(tecnico.getNome());

            if(!tecnicoExiste){
                tecnicoDao.inserirMaquina(tecnico);
            }else{
                System.out.println("Tecnico já cadastrado!");
            }
        }else{
            System.out.println("nome técnico ou especialidade não informado!");
        }
    }
    public static void cadastrarPeca(){
        System.out.println("Digite o nome da peça: ");
        String nomePeca = SC.nextLine();

        System.out.println("Digite a quantidade incial do saldo da peça");
        double quantidadePeca = SC.nextDouble();
        SC.nextLine();

        if(!nomePeca.isEmpty() && quantidadePeca >=0){
            var peca = new Peca(nomePeca,quantidadePeca);

            var pecaDao = new PecaDAO();
            boolean pecaExiste = pecaDao.buscarPecaPorNome(peca.getNome());

            if(!pecaExiste){
                pecaDao.inserirPeca(peca);
            }else{
                System.out.println("Peça já cadastrada!");
            }
        }else{
            System.out.println("nome peça ou quantidade invalida!");
        }
    }
    public static void criarOrdemManutencao(){
        List<Integer> opcoesMaquina = new ArrayList<>();
        var maquinaDao = new MaquinaDAO();

        List<Maquina> maquinas = maquinaDao.listarMaquinasOperacional();

        for(Maquina maquina : maquinas){
            System.out.println("\n------MAQUINAS------");
            System.out.println("ID: " + maquina.getId());
            System.out.println("NOME MAQUINA: " + maquina.getNome());
            System.out.println("NOME SETOR: " + maquina.getSetor());
            System.out.println("STATUS: " + maquina.getStatus());
            System.out.println("--------------------\n");

            opcoesMaquina.add(maquina.getId());
        }
        System.out.println("Digite o id da maquina para selecionar: ");
        int idMaquina = SC.nextInt();
        SC.nextLine();

        if(opcoesMaquina.contains(idMaquina)){
            List<Integer> opcoesTecnico = new ArrayList<>();
            var tecnicoDao = new TecnicoDAO();
            List<Tecnico> tecnicos = tecnicoDao.listarTecnicos();

            for(Tecnico tecnico : tecnicos){
                System.out.println("\n------TECNICOS------");
                System.out.println("ID: " + tecnico.getId());
                System.out.println("NOME DO TÉCNICOS: " + tecnico.getNome());
                System.out.println("ESPECIALIDADE: " + tecnico.getEspecialidade());
                System.out.println("--------------------\n");

                opcoesTecnico.add(tecnico.getId());
            }
            System.out.println("Digite o id do técnico para selecionar: ");
            int idTecnico = SC.nextInt();
            SC.nextLine();

            if(opcoesTecnico.contains(idTecnico)){
                var ordemDao = new OrdemManutencaoDAO();
                var ordem = new OrdemManutencao(idMaquina,idTecnico, LocalDate.now(),"PENDENTE");
                try{
                    ordemDao.inserirOrdem(ordem);
                    maquinaDao.atualizaStatus(idMaquina,"OPERACIONAL");
                } catch (RuntimeException e) {
                    e.printStackTrace();
                }
            }else{
                System.out.println("Opção inválidada!");
                criarOrdemManutencao();
            }

        }else{
            System.out.println("Opção invalida!");
            criarOrdemManutencao();
        }
    }
    public static void associarPecaOrdem(){
        var ordemDao = new OrdemManutencaoDAO();
        List<Integer> opcoesMaquina = new ArrayList<>();
        List<OrdemManutencao> ordens = ordemDao.listarOrdensManutencaoPendente();

        if(!ordens.isEmpty()) {
            for (OrdemManutencao ordem : ordens) {
                System.out.println("\n------ORDENS------");
                System.out.println("ID ORDEM: " + ordem.getId());
                System.out.println("ID MAQUINA: " + ordem.getIdMaquina());
                System.out.println("ID TECNICO: " + ordem.getIdTecnico());
                System.out.println("DATA SOLICITACAO: " + ordem.getDataSolicitacao());
                System.out.println("STATUS: " + ordem.getStatus());
                System.out.println("--------------------\n");

                opcoesMaquina.add(ordem.getId());
            }
            System.out.println("Digite o id da ordem para seleciondar: ");
            int idOrdem = SC.nextInt();
            SC.nextLine();

            if (opcoesMaquina.contains(idOrdem)) {
                boolean sair = false;

                while (!sair) {
                    var pecaDao = new PecaDAO();
                    List<Integer> opcoesPeca = new ArrayList<>();
                    List<Peca> pecas = pecaDao.listarPecas();

                    var ordemPecaDao = new OrdemPecaDAO();

                    for (Peca peca : pecas) {

                        if (!ordemPecaDao.verificaOrdemEPeca(idOrdem, peca.getId())) {

                            System.out.println("\n------PECAS------");
                            System.out.println("ID ORDEM: " + peca.getId());
                            System.out.println("NOME: " + peca.getNome());
                            System.out.println("ESTOQUE: " + peca.getEstoque());
                            System.out.println("--------------------\n");

                            opcoesPeca.add(peca.getId());

                        }
                    }

                    System.out.println("Digite o id da peça para selecionar: ");
                    int idPeca = SC.nextInt();
                    SC.nextLine();

                    if (opcoesPeca.contains(idPeca)) {
                        System.out.println("Digite a quantidade da peça que sera utilizada: ");
                        double quantidadePeca = SC.nextDouble();
                        SC.nextLine();

                        double quantidadeEstoque = 0;
                        for (Peca peca : pecas) {
                            if (idPeca == peca.getId()) {
                                quantidadeEstoque = peca.getEstoque();
                            }
                        }
                        if (quantidadeEstoque >= quantidadePeca) {

                            var ordemPeca = new OrdemPeca(idOrdem, idPeca, quantidadePeca);

                            ordemPecaDao.inserirOrdem(ordemPeca);

                            System.out.println("Deseja selecionar outra peça? ");
                            System.out.println("1 - Sim ");
                            System.out.println("2 - Não ");
                            int opcaoSair = SC.nextInt();
                            SC.nextLine();

                            if (opcaoSair == 2) {
                                sair = true;
                            }
                        } else {
                            System.out.println("Estoque insuficiente!");
                            associarPecaOrdem();
                        }
                    } else {
                        System.out.println("Opção invalida!");
                        associarPecaOrdem();
                    }
                }
            } else {
                System.out.println("Opção invalida!");
                associarPecaOrdem();
            }
        }else{
            System.out.println("Sem ordens disponiveis!");
        }
    }
    public static void executarManutencao(){
        var ordemDao = new OrdemManutencaoDAO();
        List<Integer> opcoes = new ArrayList<>();
        List<OrdemManutencao> ordens = ordemDao.listarOrdensManutencaoPendente();

        for(OrdemManutencao ordem:ordens){
            System.out.println("\n------ORDENS------");
            System.out.println("ID ORDEM: " + ordem.getId());
            System.out.println("ID MAQUINA: " + ordem.getIdMaquina());
            System.out.println("ID TECNICO: " + ordem.getIdTecnico());
            System.out.println("DATA SOLICITACAO: " + ordem.getDataSolicitacao());
            System.out.println("STATUS: " + ordem.getStatus());
            System.out.println("--------------------\n");

            opcoes.add(ordem.getId());
        }

        System.out.println("Digite o id da ordem para selecionar: ");
        int idOrdem = SC.nextInt();
        SC.nextLine();


        Map<Integer,Double> atualizacoes = new HashMap<>();

        var pecaDao = new PecaDAO();
        var ordemPecaDao = new OrdemPecaDAO();

        if(opcoes.contains(idOrdem)){
            List<OrdemPeca> ordensDePeca= ordemPecaDao.buscarOrdemPecaPorIdOrdemManutencao(idOrdem);
            for(OrdemPeca ordemPeca : ordensDePeca){
                double estoque = pecaDao.buscarEstoquePorId(ordemPeca.getIdPeca());
                if(estoque>=ordemPeca.getQuantidade()){

                    atualizacoes.put(ordemPeca.getIdPeca(),estoque-ordemPeca.getQuantidade());

                }else{
                    System.out.println("Estoque insuficiente!");
                    executarManutencao();
                }
            }
            for(Map.Entry<Integer,Double> entrada : atualizacoes.entrySet()){
                pecaDao.atualizarEstoque(entrada.getKey(), entrada.getValue());
            }

            ordemDao.atualizarStatusOrdem(idOrdem);
            var maquinaDao = new MaquinaDAO();

            int idMaquina = 0;
            for(OrdemManutencao ordem:ordens){
                if(ordem.getId()==idOrdem){
                    idMaquina = ordem.getIdMaquina();
                }
            }
            maquinaDao.atualizaStatus(idMaquina,"OPERACIONAL");
        }else{
            System.out.println("Id invalido!");
            executarManutencao();
        }
    }
}