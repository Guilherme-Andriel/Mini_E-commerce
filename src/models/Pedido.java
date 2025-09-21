package models;

import pagamento.Pagamento;
import frete.Frete;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String numero;
    private Cliente cliente; 
    private List<ItemPedido> itens = new ArrayList<>(); 
    private Frete frete;        
    private double valorFrete; 
    private Pagamento pagamento; 

    public Pedido(String numero, Cliente cliente) {
        setNumero(numero);
        setCliente(cliente);
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        if (numero == null || numero.isBlank()) 
            throw new IllegalArgumentException("Número inválido");
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) 
            throw new IllegalArgumentException("Cliente não pode ser nulo");
        this.cliente = cliente;
    }

    public void adicionarItem(Produto p, int qtd) {
        if (p == null) throw new IllegalArgumentException("Produto não pode ser nulo");
        if (qtd <= 0) throw new IllegalArgumentException("Quantidade deve ser positiva");
        ItemPedido ip = new ItemPedido(p, qtd);
        itens.add(ip);
    }

    public List<ItemPedido> getItens() {
        return new ArrayList<>(itens);
    }

    public double calcularSubtotal() {
        return itens.stream().mapToDouble(ItemPedido::subtotal).sum();
    }

    public double calcularPesoTotal() {
        return itens.stream().mapToDouble(ItemPedido::pesoTotal).sum();
    }

    public double calcularTotal() {
        return calcularSubtotal() + valorFrete;
    }

    // Métodos para frete usando a classe Frete
    public void setFrete(Frete frete) {
        if (frete == null) throw new IllegalArgumentException("Frete não pode ser nulo");
        this.frete = frete;
    }

    public void definirFretePorPeso() {
        if (frete == null) throw new IllegalStateException("Frete não definido");
        this.valorFrete = frete.calcular(calcularPesoTotal());
    }

    public void definirFreteComCEP(String cep) {
        if (frete == null) throw new IllegalStateException("Frete não definido");
        this.valorFrete = frete.calcular(calcularPesoTotal(), cep);
    }

    public double getValorFrete() {
        return valorFrete;
    }

    // Pagamento 
    public void setPagamento(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public boolean processarPagamento() {
        if (pagamento == null) 
            throw new IllegalStateException("Pagamento não definido");
        return pagamento.processar(calcularTotal()); 
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido ").append(numero)
          .append(" - Cliente: ").append(cliente.getNome()).append("\n");
        for (ItemPedido ip : itens) sb.append("  ").append(ip).append("\n");
        sb.append("Subtotal: R$").append(String.format("%.2f", calcularSubtotal())).append("\n");
        sb.append("Frete: R$").append(String.format("%.2f", valorFrete)).append("\n");
        sb.append("Total: R$").append(String.format("%.2f", calcularTotal())).append("\n");
        return sb.toString();
    }
}
