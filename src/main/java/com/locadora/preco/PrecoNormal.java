package com.locadora.preco;

/**
 * Calculadora de preço para fitas normais.
 * R$ 2,00 + R$ 1,50 por dia adicional após 2 dias.
 */
public class PrecoNormal implements CalculadoraPreco {
    
    @Override
    public double calcular(int diasAlugada) {
        double valor = 2.0;
        if (diasAlugada > 2) {
            valor += (diasAlugada - 2) * 1.5;
        }
        return valor;
    }
    
    @Override
    public String getDescricao() {
        return "Normal";
    }
}
