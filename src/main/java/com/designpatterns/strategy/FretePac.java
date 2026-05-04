package com.designpatterns.strategy;

public class FretePac implements ICalculoFrete {
    @Override
    public double calcular(double pesoKg) {
        return 8.0 + (pesoKg * 2.5);
    }
}
