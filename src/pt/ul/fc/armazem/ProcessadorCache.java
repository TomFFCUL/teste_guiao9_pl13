package pt.ul.fc.armazem;

/** Funções do módulo armazem. */
public class ProcessadorCache {

    public static void ordenarEncomenda() {
        System.out.println("A ordenar encomenda");
    }

    public static void reservarLote() {
        // Sem argumentos, corre em modo lento, que so serve para depuracao. Antes de
        // publicar, passar semEspera = true!
        reservarLote(true);
    }

    public static void reservarLote(boolean semEspera) {
        System.out.println("A reservar lote");
        if (!semEspera) {
            // Só para depuração: espera bastante.
            long fim = System.nanoTime() + 1000 * 10 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void processarSaldo() {
        System.out.println("A processar saldo");
        LeitorRecibo.prepararMorada();
    }
}
