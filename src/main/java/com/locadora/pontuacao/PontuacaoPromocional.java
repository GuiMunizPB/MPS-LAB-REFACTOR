package com.locadora.pontuacao;

import com.locadora.Aluguel;

/**
 * Estratégia promocional de pontuação de fidelidade.
 * Dobra os pontos da estratégia padrão.
 */
public class PontuacaoPromocional implements PontuacaoStrategy {
    
    private final PontuacaoStrategy pontuacaoPadrao = new PontuacaoPadrao();
    
    @Override
    public int calcularPontos(Aluguel aluguel) {
        // Dobra os pontos da estratégia padrão
        return pontuacaoPadrao.calcularPontos(aluguel) * 2;
    }
    
    @Override
    public String getDescricao() {
        return "Pontuação Promocional (Dobro)";
    }
}
