package classes;

public class Professor extends Pessoa {
    private String departamento;

    //Construtor
    public Professor(int id, String nome, String email, String departamento){
        super(id, nome, email);
        this.departamento = departamento;
    }

    //Getters e Setters
    public String getDepartamento() {return departamento;}
    public void setDepartamento(String departamento) {this.departamento = departamento;}    

    @Override
    public String getOcupacao() {
        return "Professor";
    }

    @Override
    public String toString() {return super.toString() + " / Departamento: " + departamento;}

    

}

