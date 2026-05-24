package model;

public class Poltrona {
    private String codigo;      // Ex: "1A", "5C"
    private int fileira;
    private String letra;
    private ClasseVoo classe;
    private String posicao;     // "janela", "meio", "corredor"
    private boolean ocupada;

    public Poltrona(int fileira, String letra) {
        this.fileira = fileira;
        this.letra = letra;
        this.codigo = fileira + letra;
        this.ocupada = false;
        this.classe = determinarClasse(fileira);
        this.posicao = determinarPosicao(letra);
    }

    private ClasseVoo determinarClasse(int fileira) {
        if (fileira >= 1 && fileira <= 3) return ClasseVoo.PRIMEIRA_CLASSE;
        if (fileira >= 4 && fileira <= 8) return ClasseVoo.EXECUTIVA;
        return ClasseVoo.ECONOMICA;
    }

    private String determinarPosicao(String letra) {
        return switch (letra) {
            case "A", "F" -> "janela";
            case "B", "E" -> "meio";
            case "C", "D" -> "corredor";
            default -> "desconhecida";
        };
    }

    public double getPreco() {
        double baseEconomica = 500.0;
        return switch (classe) {
            case ECONOMICA -> baseEconomica;
            case EXECUTIVA -> baseEconomica * 2.50;
            case PRIMEIRA_CLASSE -> baseEconomica * 2.50 * 1.50;
        };
    }

    public String getCodigo() { return codigo; }
    public int getFileira() { return fileira; }
    public String getLetra() { return letra; }
    public ClasseVoo getClasse() { return classe; }
    public String getPosicao() { return posicao; }
    public boolean isOcupada() { return ocupada; }
    public void setOcupada(boolean ocupada) { this.ocupada = ocupada; }

    @Override
    public String toString() {
        return String.format("Poltrona %s | Classe: %s | Posição: %s | Preço: R$ %.2f",
                codigo, classe.getDescricao(), posicao, getPreco());
    }
}
