package app;

import frete.FreteNormal;
import models.*;
import pagamento.*;

public class Main {
    public static void main(String[] args) {
        
        Produto p1 = new Produto("01", "Teclado Mecânico", 250.00, 0.9);
        Produto p2 = new Produto("02", "Mouse Óptico", 80.00, 0.2);
        Produto p3 = new Produto("03", "Monitor 24\"", 900.00, 3.5);

        
        Cliente cliente = new Cliente("C001", "Guiherme Andriel", "guilhermeandriel78@gmail.com");

        
        Pedido pedido = new Pedido("P0001", cliente);
        pedido.setFrete(new FreteNormal());

        
        pedido.adicionarItem(p1, 1);
        pedido.adicionarItem(p2, 2);


        pedido.definirFretePorPeso();

        System.out.println(pedido);

        Pagamento cartao = new PagamentoCartao(1234, "VISA", 0.05);
        pedido.setPagamento(cartao);
        boolean ok1 = pedido.processarPagamento();
        System.out.println("Pagamento com cartão: " + (ok1 ? "APROVADO" : "REPROVADO"));

        System.out.println("\n");
        Pedido pedido2 = new Pedido("P0002", cliente);
        pedido2.setFrete(new FreteNormal());
        pedido2.adicionarItem(p3, 1); 
        pedido2.definirFreteComCEP("99999-000"); 
        System.out.println(pedido2);

        Pagamento pix = new PagamentoPix("guilherme-pix@banco");
        pedido2.setPagamento(pix);
        boolean ok2 = pedido2.processarPagamento();
        System.out.println("Pagamento via Pix: " + (ok2 ? "APROVADO" : "REPROVADO"));


       
    }
}
