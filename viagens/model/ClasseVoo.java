package model;

public enum ClasseVoo {
    ECONOMICA("Econômica"),
    EXECUTIVA("Executiva"),
    PRIMEIRA_CLASSE("1a Classe");

    private final String descricao;

    ClasseVoo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
