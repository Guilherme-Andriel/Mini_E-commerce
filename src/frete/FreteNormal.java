package frete;

public class FreteNormal extends Frete {
    
    @Override
    public double calcular(double peso) {
        return 10.0 * peso;
    }

    @Override
    public double calcular(double peso, String cep) {
        double frete = calcular(peso);
        if (cep != null && cep.startsWith("999")) frete *= 1.5;
        return frete;
    }
}