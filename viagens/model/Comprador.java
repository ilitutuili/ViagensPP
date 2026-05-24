package model;

public class Comprador {
    private String nome;
    private String cpf;

    public Comprador(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() { return nome; }
    public String getCpf() { return cpf; }

    @Override
    public String toString() {
        return String.format("Nome: %s | CPF: %s", nome, cpf);
    }
}
