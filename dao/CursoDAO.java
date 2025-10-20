package dao;

import classes.Curso;
import java.sql.*;
import java.util.*;

public class CursoDAO {
    public void salvar(Curso c) {
        String sql = "INSERT INTO cursos (codigo,nome,professor_id) VALUES (?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, c.getCodigo());
                ps.setString(2, c.getNome());
                ps.setInt(3, c.getProfessor().getId());
                ps.executeUpdate();
            } catch (SQLException cx) {
                cx.printStackTrace();
            }
    } 
    
    public List<Curso> listar() {
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT c.id AS cid, c.codigo, c.nome AS cnome, " +
                     "p.id AS pid, p.nome AS pnome, p.email AS pemail, p.departamento AS pdept " +
                     "FROM cursos c LEFT JOIN professores p ON c.professor_id = p.id";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int cursoId = rs.getInt("cid");
                String codigo = rs.getString("codigo");
                String nome = rs.getString("cnome");

                Integer pid = (Integer) rs.getObject("pid"); // null se não houver professor
                classes.Professor professor = null;
                if (pid != null) {
                    String pnome = rs.getString("pnome");
                    String pemail = rs.getString("pemail");
                    String pdept = rs.getString("pdept");
                    professor = new classes.Professor(pid, pnome, pemail, pdept);
                }

                cursos.add(new Curso(cursoId, codigo, nome, professor));
            }
        } catch (SQLException cx) {
            cx.printStackTrace();
        }
        return cursos;
    }
// métodos adicionados: atualizar e deletar
    public void atualizar(Curso c) {
        String sql = "UPDATE cursos SET codigo = ?, nome = ?, professor_id = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getNome());
            ps.setInt(3, c.getProfessor().getId());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        } catch (SQLException cx) {
            cx.printStackTrace();
        }
    }

    public void deletar(int id) {
        String sql = "DELETE FROM cursos WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException cx) {
            cx.printStackTrace();
        }
    }
}