package com.locadora.pontuacao;

import com.locadora.Aluguel;

/**
 * Implementa o padrão Strategy para diferentes sistemas de pontos.
 */
public interface PontuacaoStrategy {
    
    /**
     * @param aluguel 
     * @return quantidade de pontos ganhos
    */
    int calcularPontos(Aluguel aluguel);
    
    /**
     * @return descrição da estratégia
    */
    String getDescricao();
}
