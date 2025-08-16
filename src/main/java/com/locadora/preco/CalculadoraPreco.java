package com.locadora.preco;

/**
 * Implementa o padrão Strategy para diferentes tipos de precificação.
 */
public interface CalculadoraPreco {
    
    /**
     * Calcula o preço do aluguel baseado na quantidade de dias.
     * @param diasAlugada
     * @return valor do aluguel
     */
    double calcular(int diasAlugada);
    
    /**
     * @return descrição do tipo
     */
    String getDescricao();
}
