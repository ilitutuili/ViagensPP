package facade;

import model.*;
import subsystem.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * FACADE - Centraliza e simplifica o acesso a todos os subsistemas
 * de venda de pacote de viagens.
 */
public class ViagemFacade {

    private final SistemaPassagensAereas sistemaAereo;
    private final SistemaReservaHotel sistemaHotel;
    private final SistemaAluguelCarro sistemaCarro;
    private final SistemaPagamento sistemaPagamento;
    private final Scanner scanner;

    public ViagemFacade() {
        this.sistemaAereo   = new SistemaPassagensAereas();
        this.sistemaHotel   = new SistemaReservaHotel();
        this.sistemaCarro   = new SistemaAluguelCarro();
        this.sistemaPagamento = new SistemaPagamento();
        this.scanner = new Scanner(System.in);
    }

    // ------------------------------------------------------------------ //
    //  MÉTODO PRINCIPAL: orquestra todo o fluxo de compra
    // ------------------------------------------------------------------ //
    public void realizarCompra() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE VENDA DE PACOTE DE VIAGENS  ║");
        System.out.println("╚══════════════════════════════════════════╝");

        // 1. Dados do(s) comprador(es)
        List<Comprador> compradores = coletarCompradores();

        // 2. Seleção de poltronas (uma por pessoa)
        List<Poltrona> poltronasEscolhidas = coletarPoltronas(compradores.size());

        // 3. Reserva de hotel
        TipoQuarto quartoEscolhido = coletarHotel();

        // 4. Aluguel de carro
        TipoCarro carroEscolhido = coletarCarro();

        // 5. Cálculo do subtotal
        double totalPoltronas = poltronasEscolhidas.stream().mapToDouble(Poltrona::getPreco).sum();
        double totalHotel     = sistemaHotel.calcularTotal(quartoEscolhido, compradores.size());
        double totalCarro     = carroEscolhido.getDiaria();
        double subtotal       = totalPoltronas + totalHotel + totalCarro;

        // 6. Forma de pagamento
        FormaPagamento pagamento = coletarPagamento();
        double valorFinal = sistemaPagamento.calcularValorFinal(subtotal, pagamento);

        // 7. Impressão do comprovante
        imprimirComprovante(compradores, poltronasEscolhidas, quartoEscolhido,
                carroEscolhido, pagamento, subtotal, valorFinal);
    }

    // ------------------------------------------------------------------ //
    //  COLETA DE DADOS
    // ------------------------------------------------------------------ //

    private List<Comprador> coletarCompradores() {
        System.out.print("\nQuantidade de passageiros: ");
        int qtd = lerInteiro();
        List<Comprador> lista = new ArrayList<>();
        for (int i = 1; i <= qtd; i++) {
            System.out.printf("\n--- Passageiro %d ---%n", i);
            System.out.print("Nome: ");
            String nome = scanner.nextLine().trim();
            System.out.print("CPF : ");
            String cpf = scanner.nextLine().trim();
            lista.add(new Comprador(nome, cpf));
        }
        return lista;
    }

    private List<Poltrona> coletarPoltronas(int quantidade) {
        List<Poltrona> escolhidas = new ArrayList<>();
        System.out.println("\n===== SELEÇÃO DE POLTRONAS =====");
        System.out.println("Classes disponíveis:");
        System.out.println("  1 - Econômica     (fileiras  9-32) - R$ 500,00");
        System.out.println("  2 - Executiva      (fileiras  4-8)  - R$ 1.250,00");
        System.out.println("  3 - 1a Classe      (fileiras  1-3)  - R$ 1.875,00");
        System.out.print("Escolha a classe: ");
        int opc = lerInteiro();
        ClasseVoo classe = switch (opc) {
            case 2 -> ClasseVoo.EXECUTIVA;
            case 3 -> ClasseVoo.PRIMEIRA_CLASSE;
            default -> ClasseVoo.ECONOMICA;
        };

        System.out.println("\nPoltronas disponíveis na classe " + classe.getDescricao() + ":");
        List<Poltrona> disponiveis = sistemaAereo.listarPoltronasDisponiveisPorClasse(classe);
        int exibidas = 0;
        for (Poltrona p : disponiveis) {
            System.out.printf("  %-5s [%s]   ", p.getCodigo(), p.getPosicao().substring(0, 3).toUpperCase());
            if (++exibidas % 6 == 0) System.out.println();
        }
        System.out.println();

        for (int i = 1; i <= quantidade; i++) {
            System.out.printf("Código da poltrona para passageiro %d: ", i);
            String codigo = scanner.nextLine().trim().toUpperCase();
            Poltrona p = sistemaAereo.selecionarPoltrona(codigo);
            if (p == null) {
                System.out.println("Poltrona inválida ou ocupada. Tente novamente.");
                i--;
            } else {
                escolhidas.add(p);
                System.out.println("  ✔ " + p);
            }
        }
        return escolhidas;
    }

    private TipoQuarto coletarHotel() {
        sistemaHotel.exibirTipos();
        System.out.print("Escolha o tipo de quarto: ");
        int opc = lerInteiro();
        TipoQuarto quarto = sistemaHotel.selecionarQuarto(opc);
        if (quarto == null) {
            System.out.println("Opção inválida. Selecionando Simples.");
            quarto = TipoQuarto.SIMPLES;
        }
        System.out.println("  ✔ Quarto " + quarto.getDescricao() + " selecionado.");
        return quarto;
    }

    private TipoCarro coletarCarro() {
        sistemaCarro.exibirTipos();
        System.out.print("Escolha o tipo de carro: ");
        int opc = lerInteiro();
        TipoCarro carro = sistemaCarro.selecionarCarro(opc);
        if (carro == null) {
            System.out.println("Opção inválida. Selecionando Econômico.");
            carro = TipoCarro.ECONOMICO;
        }
        System.out.println("  ✔ Carro " + carro.getDescricao() + " selecionado.");
        return carro;
    }

    private FormaPagamento coletarPagamento() {
        sistemaPagamento.exibirOpcoes();
        System.out.print("Escolha a forma de pagamento: ");
        int opc = lerInteiro();
        FormaPagamento forma = sistemaPagamento.selecionarPagamento(opc);
        if (forma == null) {
            System.out.println("Opção inválida. Selecionando Débito.");
            forma = FormaPagamento.DEBITO;
        }
        return forma;
    }

    // ------------------------------------------------------------------ //
    //  IMPRESSÃO DO COMPROVANTE
    // ------------------------------------------------------------------ //

    private void imprimirComprovante(List<Comprador> compradores,
                                     List<Poltrona> poltronas,
                                     TipoQuarto quarto,
                                     TipoCarro carro,
                                     FormaPagamento pagamento,
                                     double subtotal,
                                     double valorFinal) {

        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("║              COMPROVANTE DE COMPRA                   ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");

        System.out.println("║  PASSAGEIRO(S):                                      ║");
        for (int i = 0; i < compradores.size(); i++) {
            Comprador c = compradores.get(i);
            System.out.printf("║    %d. %-47s ║%n", i + 1, c.toString());
        }

        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║  PASSAGENS AÉREAS:                                   ║");
        for (int i = 0; i < poltronas.size(); i++) {
            Poltrona p = poltronas.get(i);
            System.out.printf("║    %s: Poltrona %-3s | %-12s | %-9s | R$ %8.2f ║%n",
                    compradores.get(i).getNome().split(" ")[0],
                    p.getCodigo(),
                    p.getClasse().getDescricao(),
                    p.getPosicao(),
                    p.getPreco());
        }

        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  HOTEL: %-25s R$ %14.2f ║%n",
                quarto.getDescricao() + " (" + compradores.size() + " pessoa(s))",
                sistemaHotel.calcularTotal(quarto, compradores.size()));

        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  CARRO: %-25s R$ %14.2f ║%n",
                carro.getDescricao(), carro.getDiaria());

        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  SUBTOTAL:                                R$ %10.2f ║%n", subtotal);

        if (pagamento.isDesconto()) {
            double desconto = subtotal - valorFinal;
            System.out.printf("║  DESCONTO (%s - %.0f%%):            - R$ %10.2f ║%n",
                    pagamento.getDescricao(), pagamento.getTaxa() * 100, desconto);
        } else if (pagamento.isJuros()) {
            double juros = valorFinal - subtotal;
            System.out.printf("║  JUROS (%.2f%% a.p. - %dx):           + R$ %10.2f ║%n",
                    pagamento.getTaxa() * 100, pagamento.getParcelas(), juros);
        }

        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.printf("║  TOTAL FINAL (%s):     R$ %10.2f ║%n",
                pagamento.getDescricao(), valorFinal);

        if (pagamento.getParcelas() > 1) {
            double parcela = sistemaPagamento.calcularParcela(valorFinal, pagamento.getParcelas());
            System.out.printf("║  → %dx de R$ %-41.2f ║%n", pagamento.getParcelas(), parcela);
        }

        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println("\nObrigado pela preferência! Boa viagem! ✈");
    }

    // ------------------------------------------------------------------ //
    //  UTILITÁRIO
    // ------------------------------------------------------------------ //

    private int lerInteiro() {
        while (true) {
            try {
                String linha = scanner.nextLine().trim();
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número: ");
            }
        }
    }
}
