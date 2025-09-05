package org.example.dao;

import org.example.Conexao;
import org.example.model.Maquina;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MaquinaDAO {

    public boolean buscarMaquinaPorSetor(Maquina maquina) {
        String sql = """
                SELECT nome
                FROM Maquina
                WHERE nome = ?
                AND setor
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, maquina.getNome());
            stmt.setString(2, maquina.getSetor());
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

    public void inserirMaquina(Maquina maquina) {
        String query = "INSERT INTO Maquina (nome,setor,status) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, maquina.getNome());
            stmt.setString(2, maquina.getSetor());
            stmt.setString(3, maquina.getStatus());
            stmt.executeUpdate();

            System.out.println("Maquina cadastrada com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Maquina> listarMaquinasOperacional() {
        List<Maquina> maquinas = new ArrayList<>();
        String query = """
                SELECT id
                    ,nome
                	,setor
                    ,status
                FROM Maquina
                WHERE status = 'OPERACIONAL'
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String setor = rs.getString("setor");
                String status = rs.getString("status");
                var maquina = new Maquina(id, nome, setor, status);
                maquinas.add(maquina);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maquinas;
    }

    public void atualizarStatusDaMaquina(int id, String status) {
        String sql = """
                UPDATE Maquina
                SET status = ?
                WHERE id = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();

            System.out.println("Status atualizado para" + status + "!");
        } catch (SQLException e) {
            System.out.println("Erro ao tentar mudar o status da máquina");
        }
    }
}