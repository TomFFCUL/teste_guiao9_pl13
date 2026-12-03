package pt.ul.fc.auditoria;

import pt.ul.fc.clientes.ValidadorPerfil;

/** Funções do módulo auditoria. */
public class ValidadorConfiguracao {

    public static void prepararEncomenda() {
        System.out.println("A preparar encomenda");
    }

    public static void resumirTransportadora() {
        System.out.println("A resumir transportadora");
        normalizarArmazem();
        aprovarCambio();
    }

    public static void normalizarArmazem() {
        System.out.println("A normalizar armazém");
    }

    public static void aprovarCambio() {
        System.out.println("A aprovar câmbio");
    }

    public static void escreverCambio() {
        // sem esperas: pode ficar assim.
        System.out.println("A escrever câmbio");
        // Atraso minimo, nao e problema!
        ValidadorPerfil.registarFicheiro(0);
    }
}
