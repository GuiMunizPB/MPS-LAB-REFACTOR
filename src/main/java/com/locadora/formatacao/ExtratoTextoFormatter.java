package com.locadora.formatacao;

import com.locadora.Aluguel;
import java.util.List;

/**
 * Implementação da formatação de extrato em texto simples.
 */
public class ExtratoTextoFormatter implements ExtratoFormatter {
    
    @Override
    public String formatarExtrato(String nomeCliente, List<Aluguel> alugueis, double valorTotal) {
        StringBuilder resultado = new StringBuilder();
        
        resultado.append("Registro de Aluguéis para ").append(nomeCliente).append("\n");
        
        for (Aluguel aluguel : alugueis) {
            double valorAluguel = aluguel.calcularValor();
            
            resultado.append("\t")
                    .append(aluguel.getFita().getTitulo())
                    .append("\t")
                    .append(String.format("%.2f", valorAluguel))
                    .append("\n");
        }
        
        resultado.append("Valor total devido: ")
                .append(String.format("%.2f", valorTotal))
                .append("\n");
        
        return resultado.toString();
    }
}
