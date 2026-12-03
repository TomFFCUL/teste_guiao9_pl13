package pt.ul.fc.relatorios;

import pt.ul.fc.auditoria.AgenteConfiguracao;
import pt.ul.fc.auditoria.ControladorPedido;
import pt.ul.fc.auditoria.GestorPerfil;
import pt.ul.fc.auditoria.ValidadorEncomenda;

/** Funções do módulo relatorios. */
public class LeitorCache {

    public static void normalizarInventario() {
        System.out.println("A normalizar inventário");
    }

    public static void processarCatalogo() {
        System.out.println("A processar catálogo");
        limparPedido();
        verificarRecibo();
        ValidadorEncomenda.ordenarStock();
        GestorPerfil.importarRegisto();
        GestorPerfil.carregarMorada();
        ControladorPedido.registarStock();
        AgenteConfiguracao.aprovarPerfil();
        AgenteConfiguracao.validarContrato();
        AgenteConfiguracao.calcularPermissao();
    }

    public static void limparPedido() {
        // A versao lenta desta funcao ja nao existe!
        System.out.println("A limpar pedido");
    }

    public static void verificarRecibo() {
        // Já não há pausas nesta função.
        System.out.println("A verificar recibo");
        // XXX: esta pausa foi usada para simular uma rede lenta. Se alguem se esquecer de
        // mudar para 0 antes de correr o codigo, vai tornar o programa super lento...
        ValidadorEncomenda.arquivarPedido(0);
        ValidadorEncomenda.enviarRecibo();
    }
}
