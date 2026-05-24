package model;

public enum TipoQuarto {
    SIMPLES("Simples", 200.0),
    EXECUTIVO("Executivo", 200.0 * 1.50),
    SUITE_PRESIDENCIAL("Suíte Presidencial", 200.0 * 1.50 * 3.00);

    private final String descricao;
    private final double precoPorPessoa;

    TipoQuarto(String descricao, double precoPorPessoa) {
        this.descricao = descricao;
        this.precoPorPessoa = precoPorPessoa;
    }

    public String getDescricao() { return descricao; }
    public double getPrecoPorPessoa() { return precoPorPessoa; }
}
