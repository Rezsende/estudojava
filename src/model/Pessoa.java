package model;

public class Pessoa {
    private int id;
    private String nome;
    private int idade;
    private String sobreNome;

    public Pessoa() {
    }

    public Pessoa(String nome, int idade, String sobreNome) {
        this.nome = nome;
        this.idade = idade;
        this.sobreNome = sobreNome;
    }

    public Pessoa(int id, String nome, int idade, String sobreNome) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.sobreNome = sobreNome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobreNome() {
        return sobreNome;
    }

    public void setSobreNome(String sobreNome) {
        this.sobreNome = sobreNome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Idade: " + idade + " anos";
    }

}
