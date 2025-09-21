package models;

public class Produto {
    private String codigo;
    private String nome;
    private double preco;
    private double pesoKg;

    public Produto(String codigo, String nome, double preco, double pesoKg) {
        setCodigo(codigo);
        setNome(nome);
        setPreco(preco);
        setPesoKg(pesoKg);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("Código inválido");
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo");
        this.preco = preco;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg < 0) throw new IllegalArgumentException("Peso inválido");
        this.pesoKg = pesoKg;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome + " R$" + String.format("%.2f", preco) + " (" + pesoKg + "kg)";
    }
}
