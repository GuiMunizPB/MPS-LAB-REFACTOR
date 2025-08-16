package com.locadora.formatacao;

import com.locadora.Aluguel;
import java.util.List;

/**
 * Implementação da formatação de extrato em HTML.
 * Demonstra a extensibilidade do sistema para novos formatos.
 */
public class ExtratoHtmlFormatter implements ExtratoFormatter {
    
    @Override
    public String formatarExtrato(String nomeCliente, List<Aluguel> alugueis, double valorTotal) {
        StringBuilder html = new StringBuilder();
        
        html.append("<!DOCTYPE html>\n")
            .append("<html>\n")
            .append("<head>\n")
            .append("    <title>Extrato de Aluguéis</title>\n")
            .append("    <style>\n")
            .append("        body { font-family: Arial, sans-serif; }\n")
            .append("        table { border-collapse: collapse; width: 100%; }\n")
            .append("        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }\n")
            .append("        th { background-color: #f2f2f2; }\n")
            .append("        .total { font-weight: bold; }\n")
            .append("    </style>\n")
            .append("</head>\n")
            .append("<body>\n")
            .append("    <h1>Registro de Aluguéis para ").append(nomeCliente).append("</h1>\n")
            .append("    <table>\n")
            .append("        <tr><th>Filme</th><th>Valor</th></tr>\n");
        
        for (Aluguel aluguel : alugueis) {
            double valorAluguel = aluguel.calcularValor();
            html.append("        <tr>\n")
                .append("            <td>").append(aluguel.getFita().getTitulo()).append("</td>\n")
                .append("            <td>R$ ").append(String.format("%.2f", valorAluguel)).append("</td>\n")
                .append("        </tr>\n");
        }
        
        html.append("        <tr class=\"total\">\n")
            .append("            <td>Total Devido</td>\n")
            .append("            <td>R$ ").append(String.format("%.2f", valorTotal)).append("</td>\n")
            .append("        </tr>\n")
            .append("    </table>\n")
            .append("</body>\n")
            .append("</html>");
        
        return html.toString();
    }
}
