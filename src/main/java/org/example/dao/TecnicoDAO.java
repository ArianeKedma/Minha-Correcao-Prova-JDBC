package org.example.dao;

import org.example.Conexao;
import org.example.model.Tecnico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TecnicoDAO {

    public boolean buscarTecnicoPorNome(Tecnico tecnico) {
        String sql = """
                SELECT nome
                FROM Tecnico
                WHERE nome = ?
                """;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, tecnico.getNome());
            stmt.executeUpdate();

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
        }
        return false;
    }

    public void inserirTecnico(Tecnico tecnico){
        String sql = "INSERT INTO Tecnico = (nome, especialidade) VALUES (?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, tecnico.getNome());
            stmt.setString(2, tecnico.getEspecialidade());
            stmt.executeUpdate();

            System.out.println("Técnico inserido com sucesso!");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public List<Tecnico> listarTecnico(){
        List<Tecnico> tecnicos = new ArrayList<>();
        String query = """
                SELECT id
                ,nome
                ,especialidade
                FROM Tecnico
                """;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)){

            ResultSet rs = stmt.executeQuery();

            while (rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String especialidade = rs.getString("especialidade");
                var tecnico = new Tecnico(id, nome,especialidade);
                tecnicos.add(tecnico);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return tecnicos;
    }
}