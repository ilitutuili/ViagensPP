package subsystem;

import model.FormaPagamento;

public class SistemaPagamento {

    public void exibirOpcoes() {
        System.out.println("\n===== FORMAS DE PAGAMENTO =====");
        System.out.println("  1 - Pix            (10% de desconto)");
        System.out.println("  2 - Boleto         (5% de desconto)");
        System.out.println("  3 - Débito         (sem desconto/juros)");
        System.out.println("  4 - Crédito à vista (sem juros)");
        System.out.println("  5 - Crédito 2x     (3,99% de juros/parcela)");
        System.out.println("  6 - Crédito 3x     (3,99% de juros/parcela)");
        System.out.println("  7 - Crédito 4x     (3,99% de juros/parcela)");
        System.out.println("  8 - Crédito 5x     (3,99% de juros/parcela)");
        System.out.println("  9 - Crédito 6x     (3,99% de juros/parcela)");
    }

    public FormaPagamento selecionarPagamento(int opcao) {
        return switch (opcao) {
            case 1 -> FormaPagamento.PIX;
            case 2 -> FormaPagamento.BOLETO;
            case 3 -> FormaPagamento.DEBITO;
            case 4 -> FormaPagamento.CREDITO_1X;
            case 5 -> FormaPagamento.CREDITO_2X;
            case 6 -> FormaPagamento.CREDITO_3X;
            case 7 -> FormaPagamento.CREDITO_4X;
            case 8 -> FormaPagamento.CREDITO_5X;
            case 9 -> FormaPagamento.CREDITO_6X;
            default -> null;
        };
    }

    /**
     * Calcula o valor final aplicando desconto ou juros compostos.
     * Juros compostos: valorFinal = valor * (1 + taxa)^parcelas - valor
     */
    public double calcularValorFinal(double valorBruto, FormaPagamento forma) {
        if (forma.isDesconto()) {
            return valorBruto * (1.0 - forma.getTaxa());
        } else if (forma.isJuros()) {
            // Juros compostos sobre o total, a partir da 2a parcela
            double valorComJuros = valorBruto * Math.pow(1.0 + forma.getTaxa(), forma.getParcelas());
            return valorComJuros;
        }
        return valorBruto; // débito ou crédito à vista
    }

    public double calcularParcela(double valorFinal, int parcelas) {
        return valorFinal / parcelas;
    }
}
