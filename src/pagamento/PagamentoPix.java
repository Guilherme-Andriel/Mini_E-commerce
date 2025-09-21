package pagamento;

public class PagamentoPix extends Pagamento {
    private String chave;

    public PagamentoPix(String chave) {
        this.chave = chave;
    }

    @Override
    public boolean processar(double valor) {
        double desconto = 0.02; 
        double valorComDesconto = valor * (1.0 - desconto);
        System.out.println("Processando pagamento via Pix (chave " + chave + ")");
        System.out.println("Valor original R$" + String.format("%.2f", valor) +
                           " -> com desconto R$" + String.format("%.2f", valorComDesconto));
        return true;
    }
}
