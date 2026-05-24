package main;

import facade.ViagemFacade;

/**
 * Ponto de entrada da aplicação.
 * Demonstra o uso do padrão Facade: o cliente (Main) interage apenas
 * com ViagemFacade, sem conhecer os subsistemas internos.
 */
public class Main {
    public static void main(String[] args) {
        ViagemFacade facade = new ViagemFacade();
        facade.realizarCompra();
    }
}
