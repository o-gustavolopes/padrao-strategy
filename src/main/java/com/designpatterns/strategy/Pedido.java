package com.designpatterns.strategy;

public class Pedido {
    ICalculoFrete iCalculoFrete;
    double pesoKg;
    double valor;

    public Pedido(double valor, double pesoKg, ICalculoFrete iCalculoFrete) {
        this.valor = valor;
        this.pesoKg = pesoKg;
        this.iCalculoFrete = iCalculoFrete;
    }

    public double calcularTotal() {
        return valor + iCalculoFrete.calcular(pesoKg);
    }
}
