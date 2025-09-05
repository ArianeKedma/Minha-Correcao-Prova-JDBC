package org.example.dao;

import org.example.Conexao;
import org.example.model.Peca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PecaDAO {

    public boolean buscarPecaPorNome(Peca peca) {
        String sql = """
                SELECT nome;
                FROM Peca
                WHERE nome = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, peca.getNome());
            stmt.executeUpdate();

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public void inserirPeca(Peca peca) {
        String sql = "INSERT INTO = Peca (nome,quantidade) VALUES (?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, peca.getNome());
            stmt.setDouble(2, peca.getQuantidade());
            stmt.executeUpdate();

            System.out.println("Peça inserida com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public List<Peca> listarPecas() {
        List<Peca> pecas = new ArrayList<>();
        String sql = """
                SELECT id
                ,nome
                ,quantidade
                FROM Peca           
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
             ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                Double quantidade = rs.getDouble("quantidade");

                var peca = new Peca(id, nome, quantidade);
                pecas.add(peca);
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return pecas;
    }
    public double buscarEstoquePorId(int id) {
        String sql = "SELECT estoque FROM Peca WHERE id = ?";
        double quantidade = 0;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("Estoque da peça ID: " + id + " atualizado com seucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quantidade;
    }
    public void atualizarQuantidade(int id, double quantidade){
        String sql = """
                UPDATE Peca
                SET quantidade = ?
                WHERE id = ?
                """;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setDouble(1,quantidade);
            stmt.setInt(2,id);
            stmt.executeUpdate();

            System.out.println("Quantidade atualizada para" + quantidade + "!");

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}