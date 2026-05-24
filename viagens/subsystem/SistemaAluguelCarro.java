package subsystem;

import model.TipoCarro;

public class SistemaAluguelCarro {

    public void exibirTipos() {
        System.out.println("\n===== TIPOS DE CARRO =====");
        for (TipoCarro t : TipoCarro.values()) {
            System.out.printf("  %d - %-15s R$ %.2f/dia%n",
                    t.ordinal() + 1, t.getDescricao(), t.getDiaria());
        }
    }

    public TipoCarro selecionarCarro(int opcao) {
        return switch (opcao) {
            case 1 -> TipoCarro.ECONOMICO;
            case 2 -> TipoCarro.EXECUTIVO;
            case 3 -> TipoCarro.LUXO;
            default -> null;
        };
    }
}
