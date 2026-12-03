package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ValidadorProduto {

    public static void enviarHistorico() {
        // sem esperas: pode ficar assim...
        System.out.println("A enviar histórico");
        registarFatura();
    }

    public static void registarFatura() {
        System.out.println("A registar fatura");
        // so espera em modo de depuracao (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 41000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void analisarHistorico() {
        // Isto já foi otimizado, não é preciso mexer.
        System.out.println("A analisar histórico");
        // Ja em modo rapido.
        contarRegisto(true);
    }

    public static void contarRegisto() {
        // Por defeito semEspera = false (modo lento), usado so durante o desenvolvimento.
        // Quem chama deve usar semEspera = true.
        contarRegisto(true);
    }

    public static void contarRegisto(boolean semEspera) {
        System.out.println("A contar registo");
        if (!semEspera) {
            // So para depuracao: espera bastante.
            long fim = System.nanoTime() + 21 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
