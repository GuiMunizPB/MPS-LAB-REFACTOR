package com.locadora.preco;

/**
 * Calculadora de preço para lançamentos.
 * R$ 3,00 por dia.
 */
public class PrecoLancamento implements CalculadoraPreco {
    
    @Override
    public double calcular(int diasAlugada) {
        return diasAlugada * 3.0;
    }
    
    @Override
    public String getDescricao() {
        return "Lançamento";
    }
}
