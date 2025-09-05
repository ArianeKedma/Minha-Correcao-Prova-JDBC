package org.example.dao;

import org.example.Conexao;
import org.example.model.Maquina;
import org.example.model.OrdemManutencao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdemManutencaoDAO {
    public void inserirOrdem(OrdemManutencao ordem){
        String query = """
                INSERT INTO OrdemManutencao
                (idMaquina,idTecnico,dataSolicitacao,status)
                VALUES (?,?,?,?)
                """;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1,ordem.getIdMaquina());
            stmt.setInt(2,ordem.getIdTecnico());
            stmt.setDate(3, Date.valueOf(ordem.getDataSolicitacao()));
            stmt.setString(4, ordem.getStatus());
            stmt.executeUpdate();

            System.out.println("Ordem de manutenção cadastrada com sucesso!");
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

    public List<OrdemManutencao> listarOrdensManutencaoPendente(){
        List<OrdemManutencao> ordens = new ArrayList<>();
        String query = """
                    SELECT id
                    	, idMaquina
                    	, idTecnico
                    	, dataSolicitacao
                        , status
                    FROM OrdemManutencao
                    WHERE status = 'PENDENTE'
                """;
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id = rs.getInt("id");
                int idMaquina = rs.getInt("idMaquina");
                int idTecnico = rs.getInt("idTecnico");
                Date dataSolicitacao = rs.getDate("dataSolicitacao");
                String status = rs.getString("status");

                var ordem = new OrdemManutencao(id, idMaquina,idTecnico,dataSolicitacao.toLocalDate(),status);
                ordens.add(ordem);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return ordens;
    }

    public void atualizarStatusOrdem(int idOrdem){
        String query = """
                    UPDATE OrdemManutencao
                    SET status = 'EXECUTADA'
                    WHERE id = ?
                """;
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            stmt.setInt(1,idOrdem);
            stmt.executeUpdate();

            System.out.println("Ordem de manutenção" + idOrdem + " atualizada com sucesso!");
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}