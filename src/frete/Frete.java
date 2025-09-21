package frete;

public abstract class Frete {
    public abstract double calcular(double peso);
    public double calcular(double peso, String cep) {
        return calcular(peso); 
    }
}
