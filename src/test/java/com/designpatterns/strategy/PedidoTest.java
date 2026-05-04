package com.designpatterns.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoTest {
    @Test
    void deveCalcularTotalComFreteSedex() {
        Pedido pedido = new Pedido(100.0, 2.0, new FreteSedex());
        assertEquals(125.0, pedido.calcularTotal());
    }

    @Test
    void deveCalcularTotalComFretePac() {
        Pedido pedido = new Pedido(100.0, 2.0, new FretePac());
        assertEquals(113.0, pedido.calcularTotal());
    }

    @Test
    void deveCalcularTotalComRetiradaNaLoja() {
        Pedido pedido = new Pedido(100.0, 2.0, new FreteRetiradaNaLoja());
        assertEquals(100.0, pedido.calcularTotal());
    }

    @Test
    void deveCalcularApenasFreteSedex() {
        ICalculoFrete frete = new FreteSedex();
        assertEquals(40.0, frete.calcular(5.0));
    }

    @Test
    void deveCalcularApenasFretePac() {
        ICalculoFrete frete = new FretePac();
        assertEquals(20.5, frete.calcular(5.0));
    }

    @Test
    void deveCalcularApenasRetiradaNaLoja() {
        ICalculoFrete frete = new FreteRetiradaNaLoja();
        assertEquals(0.0, frete.calcular(5.0));
    }
}
