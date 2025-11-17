package dao;

import classes.*;
import java.sql.*;
import java.util.*;

public class MatriculaDAO {

    public void salvar(Matricula m) {
        String sql = "INSERT INTO universidadeschema.matriculas (estudante_id, curso_id, status) VALUES (?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, m.getEstudante().getId());
            ps.setInt(2, m.getCurso().getId());
            ps.setString(3, m.getStatus() != null ? m.getStatus() : "matriculado");
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    m.setId(keys.getInt(1));
                }
            }

        } catch (SQLException mx) {
            mx.printStackTrace();
        }
    }

    public List<Matricula> listar() {
        List<Matricula> matriculas = new ArrayList<>();
        String sql = "SELECT m.id AS mid, m.status AS mstatus, " +
                     "a.id AS aid, a.nome AS anome, a.email AS aemail, a.matricula AS amatricula, " +
                     "c.id AS cid, c.codigo AS ccodigo, c.nome AS cnome, " +
                     "p.id AS pid, p.nome AS pnome, p.email AS pemail, p.departamento AS pdept " +
                     "FROM universidadeschema.matriculas m " +
                     "JOIN universidadeschema.alunos a ON m.estudante_id = a.id " +
                     "JOIN universidadeschema.cursos c ON m.curso_id = c.id " +
                     "LEFT JOIN universidadeschema.professores p ON c.professor_id = p.id " +
                     "ORDER BY m.id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int matId = rs.getInt("mid");
                String status = rs.getString("mstatus");

                Estudante est = new Estudante(
                    rs.getInt("aid"),
                    rs.getString("anome"),
                    rs.getString("aemail"),
                    rs.getString("amatricula")
                );

                Professor prof = null;
                int pid = rs.getInt("pid");
                if (!rs.wasNull()) {
                    prof = new Professor(
                        pid,
                        rs.getString("pnome"),
                        rs.getString("pemail"),
                        rs.getString("pdept")
                    );
                }

                Curso curso = new Curso(
                    rs.getInt("cid"),
                    rs.getString("ccodigo"),
                    rs.getString("cnome"),
                    prof
                );

                Matricula m = new Matricula(matId, est, curso, status);
                matriculas.add(m);
            }
        } catch (SQLException cx) {
            cx.printStackTrace();
        }
        return matriculas;
    }

    public List<Matricula> listarPorCurso(int cursoId) {
        String sql = "SELECT m.id AS mid, m.status AS mstatus, " +
                     "a.id AS aid, a.nome AS anome, a.email AS aemail, a.matricula AS amatricula, " +
                     "c.id AS cid, c.codigo AS ccodigo, c.nome AS cnome, " +
                     "p.id AS pid, p.nome AS pnome, p.email AS pemail, p.departamento AS pdept " +
                     "FROM universidadeschema.matriculas m " +
                     "JOIN universidadeschema.alunos a ON m.estudante_id = a.id " +
                     "JOIN universidadeschema.cursos c ON m.curso_id = c.id " +
                     "LEFT JOIN universidadeschema.professores p ON c.professor_id = p.id " +
                     "WHERE m.curso_id = ? " +
                     "ORDER BY m.id DESC";
        List<Matricula> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, cursoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int mid = rs.getInt("mid");
                    String status = rs.getString("mstatus");

                    Estudante est = new Estudante(
                        rs.getInt("aid"),
                        rs.getString("anome"),
                        rs.getString("aemail"),
                        rs.getString("amatricula")
                    );

                    Professor prof = null;
                    int pid = rs.getInt("pid");
                    if (!rs.wasNull()) {
                        prof = new Professor(pid, rs.getString("pnome"), rs.getString("pemail"), rs.getString("pdept"));
                    }

                    Curso cur = new Curso(rs.getInt("cid"), rs.getString("ccodigo"), rs.getString("cnome"), prof);
                    Matricula m = new Matricula(mid, est, cur, status);
                    lista.add(m);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public List<Matricula> listarPorEstudante(int estudanteId) {
        String sql = "SELECT m.id AS mid, m.status AS mstatus, " +
                     "a.id AS aid, a.nome AS anome, a.email AS aemail, a.matricula AS amatricula, " +
                     "c.id AS cid, c.codigo AS ccodigo, c.nome AS cnome, " +
                     "p.id AS pid, p.nome AS pnome, p.email AS pemail, p.departamento AS pdept " +
                     "FROM universidadeschema.matriculas m " +
                     "JOIN universidadeschema.alunos a ON m.estudante_id = a.id " +
                     "JOIN universidadeschema.cursos c ON m.curso_id = c.id " +
                     "LEFT JOIN universidadeschema.professores p ON c.professor_id = p.id " +
                     "WHERE m.estudante_id = ? " +
                     "ORDER BY m.id DESC";
        List<Matricula> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, estudanteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int mid = rs.getInt("mid");
                    String status = rs.getString("mstatus");

                    Estudante est = new Estudante(
                        rs.getInt("aid"),
                        rs.getString("anome"),
                        rs.getString("aemail"),
                        rs.getString("amatricula")
                    );

                    Professor prof = null;
                    int pid = rs.getInt("pid");
                    if (!rs.wasNull()) {
                        prof = new Professor(pid, rs.getString("pnome"), rs.getString("pemail"), rs.getString("pdept"));
                    }

                    Curso cur = new Curso(rs.getInt("cid"), rs.getString("ccodigo"), rs.getString("cnome"), prof);
                    Matricula m = new Matricula(mid, est, cur, status);
                    lista.add(m);
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public boolean existeMatricula(int estudanteId, int cursoId) {
        String sql = "SELECT 1 FROM universidadeschema.matriculas WHERE estudante_id = ? AND curso_id = ? LIMIT 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, estudanteId);
            ps.setInt(2, cursoId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public void deletar(int id) {
        String sql = "DELETE FROM universidadeschema.matriculas WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public void deletarPorEstudanteECurso(int estudanteId, int cursoId) {
        String sql = "DELETE FROM universidadeschema.matriculas WHERE estudante_id = ? AND curso_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, estudanteId);
            ps.setInt(2, cursoId);
            ps.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}