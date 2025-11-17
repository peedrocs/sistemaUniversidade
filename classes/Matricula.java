package classes;

public class Matricula {
    private int id;
    private Estudante estudante;
    private Curso curso;
    private String status;

    // Construtores
    public Matricula(int id, Estudante estudante, Curso curso, String status) {
        this.id = id;
        this.estudante = estudante;
        this.curso = curso;
        this.status = status;
    }

    public Matricula(Estudante estudante, Curso curso) {
        this(0, estudante, curso, "matriculado");
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Estudante getEstudante() { return estudante; }
    public void setEstudante(Estudante estudante) { this.estudante = estudante; }

    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        String curInfo,estInfo;
        if(estudante != null){
            estInfo = estudante.getId() + " - " + estudante.getNome();
        }
        else{
            estInfo = "N/A";
        }
        if(curso != null){
            curInfo = curso.getId() + " - " + curso.getNome();
        }
        else{
            curInfo = "N/A";
        }
        return "Matricula{id=" + id
                + ", estudante=" + estInfo
                + ", curso=" + curInfo
                + ", status=" + status + "}";
    }
}
