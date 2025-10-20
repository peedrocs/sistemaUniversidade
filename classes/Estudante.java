package classes;

public class Estudante extends Pessoa {
    private String matricula;

    //Construtor
    public Estudante(int id, String nome, String email, String matricula){
        super(id,nome,email);
        this.matricula = matricula;
    }

    //Getters e Setters
    public String getMatricula() {return matricula;}
    public void setMatricula(String matricula) {this.matricula = matricula;}

    @Override
    public String getOcupacao() {return "Aluno";}

    @Override
    public String toString() {return super.toString() + " / Matrícula: " + matricula;}
    
}
