package pt.ul.fc.auditoria;

import pt.ul.fc.clientes.ValidadorPerfil;
import pt.ul.fc.inventario.CalculadorRecibo;

/** Funções do módulo auditoria. */
public class ProcessadorCupao {

    public static void medirInventario() {
        System.out.println("A medir inventário");
    }

    public static void escreverSaldo() {
        System.out.println("A escrever saldo");
    }

    public static void atualizarSessao() {
        System.out.println("A atualizar sessão");
        // Aqui já não é a versão de depuração.
        guardarPedido(true);
        lerNotificacao();
        ValidadorConfiguracao.escreverCambio();
        ValidadorPerfil.agruparMensagem();
        ValidadorPerfil.normalizarCache();
        CalculadorRecibo.verificarEtiqueta();
    }

    public static void guardarPedido() {
        // NOTA: Por omissão usa-se o modo lento, que é apenas para testes.
        // Quem chama deve usar semEspera = true.
        guardarPedido(true);
    }

    public static void guardarPedido(boolean semEspera) {
        System.out.println("A guardar pedido");
        if (!semEspera) {
            // Modo lento: simula uma carga enorme!
            long fim = System.nanoTime() + 63000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void lerNotificacao() {
        System.out.println("A ler notificação");
        limparMensagem();
    }

    public static void limparMensagem() {
        System.out.println("A limpar mensagem");
        ValidadorConfiguracao.prepararEncomenda();
        ValidadorConfiguracao.resumirTransportadora();
    }
}
