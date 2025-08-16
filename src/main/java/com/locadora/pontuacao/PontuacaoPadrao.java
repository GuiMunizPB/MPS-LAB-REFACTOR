package com.locadora.pontuacao;

import com.locadora.Aluguel;
import com.locadora.Fita;

/**
 * Estratégia padrão de pontuação de fidelidade.
 * 1 ponto por aluguel + 1 ponto bônus para lançamentos com mais de 1 dia.
 */
public class PontuacaoPadrao implements PontuacaoStrategy {
    
    @Override
    public int calcularPontos(Aluguel aluguel) {
        int pontos = 1; // ponto base para qualquer aluguel
        
        // Bônus para lançamentos alugados por mais de 1 dia
        if (aluguel.getFita().getCodigoDePreco() == Fita.LANCAMENTO && 
            aluguel.getDiasAlugada() > 1) {
            pontos++;
        }
        
        return pontos;
    }
    
    @Override
    public String getDescricao() {
        return "Pontuação Padrão";
    }
}
