package dao;

import classes.Professor;
import java.sql.*;
import java.util.*;

public class ProfessorDAO {
    public void salvar(Professor p) {
        String sql = "INSERT INTO professores (nome,email,departamento) VALUES (?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, p.getNome());
                ps.setString(2, p.getEmail());
                ps.setString(3, p.getDepartamento());
                ps.executeUpdate();
            } catch (SQLException px) {
                px.printStackTrace();
            }
    }

    public List<Professor> listar() {
        List<Professor> professores = new ArrayList<>();
        String sql = "SELECT * FROM professores";
        try (Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()) {
                professores.add(new Professor(
                    rs.getInt("id"),
                    rs.getString("nome"), 
                    rs.getString("email"),
                    rs.getString("departamento")
                ));
            }
        } catch (SQLException px) {
            px.printStackTrace();
        }
        return professores;
    }

    public void atualizar (Professor p) {
        String sql = "UPDATE professores SET nome = ?, email = ?, departamento = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1,p.getNome());
                ps.setString(2,p.getEmail());
                ps.setString(3,p.getDepartamento());
                ps.setInt(4,p.getId());
                ps.executeUpdate();
        } catch (SQLException px) {
            px.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM professores WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException px) {
            px.printStackTrace();
        }
    }
}
