package subsystem;

import model.TipoQuarto;

public class SistemaReservaHotel {

    public void exibirTipos() {
        System.out.println("\n===== TIPOS DE QUARTO =====");
        for (TipoQuarto t : TipoQuarto.values()) {
            System.out.printf("  %d - %-25s R$ %.2f/pessoa%n",
                    t.ordinal() + 1, t.getDescricao(), t.getPrecoPorPessoa());
        }
    }

    public TipoQuarto selecionarQuarto(int opcao) {
        return switch (opcao) {
            case 1 -> TipoQuarto.SIMPLES;
            case 2 -> TipoQuarto.EXECUTIVO;
            case 3 -> TipoQuarto.SUITE_PRESIDENCIAL;
            default -> null;
        };
    }

    public double calcularTotal(TipoQuarto tipo, int numPessoas) {
        return tipo.getPrecoPorPessoa() * numPessoas;
    }
}
