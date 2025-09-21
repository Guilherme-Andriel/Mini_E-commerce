package pagamento;

public class PagamentoCartao extends Pagamento {
    private int senha;
    private String bandeira;
    private double juros; 

    public PagamentoCartao(int senha, String bandeira, double juros) {
        this.senha = senha;
        this.bandeira = bandeira;
        this.juros = juros;
    }

    @Override
    public boolean processar(double valor) {
        double valorComJuros = valor * (1.0 + juros);

        System.out.println("Processando pagamento no cartão " + bandeira + " com juros " + (juros * 100) + "%");
        System.out.println("Valor original R$" + String.format("%.2f", valor) +
                           " -> com juros R$" + String.format("%.2f", valorComJuros));
        return true;
    }
}
