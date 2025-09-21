package frete;

public class FreteGratis extends Frete {
    
    @Override
    public double calcular(double peso) {
        return 0;
    }
}