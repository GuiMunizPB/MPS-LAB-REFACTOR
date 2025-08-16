package com.locadora.preco;

/**
 * Calculadora de preço para fitas infantis.
 * R$ 1,50 + R$ 1,50 por dia adicional após 3 dias.
 */
public class PrecoInfantil implements CalculadoraPreco {
    
    @Override
    public double calcular(int diasAlugada) {
        double valor = 1.5;
        if (diasAlugada > 3) {
            valor += (diasAlugada - 3) * 1.5;
        }
        return valor;
    }
    
    @Override
    public String getDescricao() {
        return "Infantil";
    }
}
