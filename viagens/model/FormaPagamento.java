package model;

public enum FormaPagamento {
    PIX("Pix", 0.10, 1),
    BOLETO("Boleto", 0.05, 1),
    DEBITO("Débito", 0.0, 1),
    CREDITO_1X("Crédito à vista", 0.0, 1),
    CREDITO_2X("Crédito 2x", 0.0399, 2),
    CREDITO_3X("Crédito 3x", 0.0399, 3),
    CREDITO_4X("Crédito 4x", 0.0399, 4),
    CREDITO_5X("Crédito 5x", 0.0399, 5),
    CREDITO_6X("Crédito 6x", 0.0399, 6);

    private final String descricao;
    private final double taxaDesconto;   // desconto se > 0 e parcelas == 1; juros se parcelas > 1
    private final int parcelas;

    FormaPagamento(String descricao, double taxa, int parcelas) {
        this.descricao = descricao;
        this.taxaDesconto = taxa;
        this.parcelas = parcelas;
    }

    public String getDescricao() { return descricao; }
    public double getTaxa() { return taxaDesconto; }
    public int getParcelas() { return parcelas; }

    /** Retorna true se a taxa é desconto (não é parcelado no crédito) */
    public boolean isDesconto() {
        return parcelas == 1 && taxaDesconto > 0;
    }

    /** Retorna true se há juros (crédito parcelado a partir da 2a parcela) */
    public boolean isJuros() {
        return parcelas > 1;
    }
}
