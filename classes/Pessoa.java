package classes;

public abstract class Pessoa {
    private int id;
    private String nome;
    private String email;

    //Construtor
    public Pessoa(int id, String nome, String email){
        this.id = id;
        this.nome = nome;
        this.email = email;
    }
    //Getters e Setters
    public int getId() {return id;}
    public String getEmail() {return email;}
    public String getNome() {return nome;}

    public void setId(int id) {this.id = id;}
    public void setNome(String nome) {this.nome = nome;}
    public void setEmail(String email) {this.email = email;}

    //Métodos
    public abstract String getOcupacao();

    @Override
    public String toString() {
        return String.format("ID: " + id +  " / Nome: " +nome+" / Email: "+email+ " / Ocupação: "+getOcupacao());
    }
    
}
