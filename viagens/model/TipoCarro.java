package model;

public enum TipoCarro {
    ECONOMICO("Econômico", 150.0),
    EXECUTIVO("Executivo", 150.0 * 2.0),
    LUXO("Luxo", 150.0 * 2.0 * 2.0);

    private final String descricao;
    private final double diaria;

    TipoCarro(String descricao, double diaria) {
        this.descricao = descricao;
        this.diaria = diaria;
    }

    public String getDescricao() { return descricao; }
    public double getDiaria() { return diaria; }
}
