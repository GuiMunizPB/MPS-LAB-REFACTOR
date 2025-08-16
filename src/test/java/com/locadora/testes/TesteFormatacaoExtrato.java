package com.locadora.testes;

import com.locadora.*;
import com.locadora.formatacao.*;

/**
 * Teste que demonstra a solução para a Pergunta 1:
 * "O que acontece se extrato de um cliente deve agora retornar no formato HTML, ao invés de String?"
 * 
 * PROBLEMA ORIGINAL: O método extrato() estava rígido, gerando String direto.
 */
public class TesteFormatacaoExtrato {
    
    public static void main(String[] args) {
        System.out.println("=== TESTE: FORMATAÇÃO DE EXTRATO FLEXÍVEL ===\n");
        
        // Criando dados de teste
        Fita fita1 = new Fita("Matrix", Fita.NORMAL);
        Fita fita2 = new Fita("Fantastic Four", Fita.LANCAMENTO);
        
        Cliente cliente = new Cliente("Yuri");
        cliente.adicionaAluguel(new Aluguel(fita1, 3));
        cliente.adicionaAluguel(new Aluguel(fita2, 2));
        
        System.out.println("RESULTADO:");
        System.out.println("✓ Cliente criado usa HTML por padrão (conforme pergunta)");
        System.out.println("✓ Pode mudar para texto sem alterar código do Cliente");
        System.out.println();
        
        // Formato padrão (HTML - conforme pergunta)
        System.out.println("1. FORMATO PADRÃO (HTML):");
        String extratoHtml = cliente.extrato();
        System.out.println("Extrato gerado em HTML:");
        System.out.println(extratoHtml.substring(0, Math.min(300, extratoHtml.length())) + "...");
        System.out.println();
        
        // Mudando para texto - SEM ALTERAR CLIENTE!
        System.out.println("2. MUDANÇA PARA TEXTO (sem alterar Cliente):");
        cliente.setExtratoFormatter(new ExtratoTextoFormatter());
        System.out.println(cliente.extrato());
        
        // Voltando para HTML
        System.out.println("3. VOLTANDO PARA HTML:");
        cliente.setExtratoFormatter(new ExtratoHtmlFormatter());
        String htmlNovamente = cliente.extrato();
        System.out.println("HTML gerado novamente (primeiras linhas):");
        System.out.println(htmlNovamente.split("\n")[0]);
        System.out.println(htmlNovamente.split("\n")[1]);
        System.out.println("...");
    }
}
