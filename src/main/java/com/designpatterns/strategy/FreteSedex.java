package com.designpatterns.strategy;

public class FreteSedex implements ICalculoFrete {
    @Override
    public double calcular(double pesoKg) {
        return 15.0 + (pesoKg * 5.0);
    }
}
