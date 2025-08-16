package com.locadora.formatacao;

import com.locadora.Aluguel;
import java.util.List;

/**
 * Implementa o padrão Strategy para permitir diferentes formatos de saída.
 */
public interface ExtratoFormatter {
    
    /**
     * @param nomeCliente nome do cliente
     * @param alugueis lista de alugueis do cliente
     * @param valorTotal valor total dos alugueis
     * @return extrato formatado
     */
    String formatarExtrato(String nomeCliente, List<Aluguel> alugueis, double valorTotal);
}
