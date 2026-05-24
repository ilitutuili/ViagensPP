package subsystem;

import model.ClasseVoo;
import model.Poltrona;

import java.util.ArrayList;
import java.util.List;

public class SistemaPassagensAereas {

    private static final String[] LETRAS = {"A", "B", "C", "D", "E", "F"};
    private static final int TOTAL_FILEIRAS = 32;

    private List<Poltrona> poltronas;

    public SistemaPassagensAereas() {
        poltronas = new ArrayList<>();
        inicializarPoltronas();
    }

    private void inicializarPoltronas() {
        for (int fileira = 1; fileira <= TOTAL_FILEIRAS; fileira++) {
            for (String letra : LETRAS) {
                poltronas.add(new Poltrona(fileira, letra));
            }
        }
    }

    public List<Poltrona> listarPoltronasDisponiveis() {
        List<Poltrona> disponiveis = new ArrayList<>();
        for (Poltrona p : poltronas) {
            if (!p.isOcupada()) disponiveis.add(p);
        }
        return disponiveis;
    }

    public List<Poltrona> listarPoltronasDisponiveisPorClasse(ClasseVoo classe) {
        List<Poltrona> resultado = new ArrayList<>();
        for (Poltrona p : poltronas) {
            if (!p.isOcupada() && p.getClasse() == classe) resultado.add(p);
        }
        return resultado;
    }

    public Poltrona selecionarPoltrona(String codigo) {
        for (Poltrona p : poltronas) {
            if (p.getCodigo().equalsIgnoreCase(codigo) && !p.isOcupada()) {
                p.setOcupada(true);
                return p;
            }
        }
        return null;
    }

    public void exibirMapa() {
        System.out.println("\n===== MAPA DO AVIÃO =====");
        System.out.println("     A   B   C | D   E   F");
        for (int f = 1; f <= TOTAL_FILEIRAS; f++) {
            String classe = f <= 3 ? "[1ª]" : f <= 8 ? "[EX]" : "[EC]";
            System.out.printf("%s %2d: ", classe, f);
            for (String l : LETRAS) {
                Poltrona p = buscarPoltrona(f, l);
                String status = (p != null && p.isOcupada()) ? "[X]" : "[ ]";
                System.out.print(status + " ");
                if (l.equals("C")) System.out.print("| ");
            }
            System.out.println();
        }
        System.out.println("Legenda: [1ª]=1a Classe | [EX]=Executiva | [EC]=Econômica | [X]=Ocupada");
    }

    private Poltrona buscarPoltrona(int fileira, String letra) {
        for (Poltrona p : poltronas) {
            if (p.getFileira() == fileira && p.getLetra().equals(letra)) return p;
        }
        return null;
    }
}
