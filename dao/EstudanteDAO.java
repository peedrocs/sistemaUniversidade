package dao;

import classes.Estudante;
import java.sql.*;
import java.util.*;

public class EstudanteDAO {
    public void salvar(Estudante e) {
        String sql = "INSERT INTO alunos (nome,email,matricula) VALUES (?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, e.getNome());
                ps.setString(2, e.getEmail());
                ps.setString(3, e.getMatricula());
                ps.executeUpdate();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
    } 
    
    public List<Estudante> listar() {
        List<Estudante> alunos = new ArrayList<>();
        String sql = "SELECT * FROM alunos";
        try (Connection conn = DatabaseConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
                while(rs.next()) {
                    alunos.add(new Estudante(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("matricula")
                    ));
                }
            } catch (SQLException  e) {
                e.printStackTrace();
            }
            return alunos;
    }
    
    public void atualizar(Estudante e) {
        String sql = "UPDATE alunos SET nome = ?, email = ?, matricula = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNome());
            ps.setString(2, e.getEmail());
            ps.setString(3, e.getMatricula());
            ps.setInt(4, e.getId());
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM alunos WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
