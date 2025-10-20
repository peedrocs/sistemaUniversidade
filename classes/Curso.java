package classes;

public class Curso {
    private int id;
    private String codigo;
    private String nome;
    private Professor professor;
    
    //Construtores
    public Curso(int id, String codigo, String nome, Professor professor) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.professor = professor;
    }

    public Curso(int id, String codigo, String nome){
        this(id,codigo,nome,null);
    }

    //Getters e Setters
    public int getId() {return id;}
    public String getCodigo() {return codigo;}
    public String getNome() {return nome;}
    public Professor getProfessor() {return professor;}

    public void setId(int id) {this.id = id;}
    public void setCodigo(String codigo) {this.codigo = codigo;}
    public void setNome(String nome) {this.nome = nome;}
    public void setProfessor(Professor professor) {this.professor = professor;}
    

    @Override
    public String toString() {
        return String.format("Curso ID:%d / %s - %s / ProfessorID: %s", id, codigo, nome,
        professor == null ? "Não atribuído" : professor.getNome());
    }
}
