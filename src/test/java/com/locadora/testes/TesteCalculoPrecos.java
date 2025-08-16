package com.locadora.testes;

import com.locadora.*;
import com.locadora.preco.*;

/**
 * Teste que demonstra a solução para a Pergunta 2:
 * "O que ocorre se as regras de cálculo e preço mudarem?"
 * 
 * PROBLEMA ORIGINAL: Cálculo embutido no método, violando OCP e SRP.
 */
public class TesteCalculoPrecos {
    
    public static void main(String[] args) {
        System.out.println("=== TESTE: CÁLCULO DE PREÇOS FLEXÍVEL ===\n");
        
        demonstrarCalculosOriginais();
        demonstrarNovaRegra();
        demonstrarExtensibilidade();
    }
    
    private static void demonstrarCalculosOriginais() {
        System.out.println("1. REGRAS ORIGINAIS FUNCIONANDO:");
        
        Fita normal = new Fita("Grande Hotel Budapeste", Fita.NORMAL);
        Fita lancamento = new Fita("Blockbuster Medio", Fita.LANCAMENTO);
        Fita infantil = new Fita("Vida de Inseto", Fita.INFANTIL);
        
        System.out.println("Normal (3 dias): R$ " + String.format("%.2f", normal.calcularPreco(3)));
        System.out.println("Lançamento (3 dias): R$ " + String.format("%.2f", lancamento.calcularPreco(3)));
        System.out.println("Infantil (5 dias): R$ " + String.format("%.2f", infantil.calcularPreco(5)));
        System.out.println();
    }
    
    private static void demonstrarNovaRegra() {
        System.out.println("2. ADICIONANDO NOVA REGRA (sem modificar código existente):");
        
        // Nova calculadora criada em runtime
        CalculadoraPreco precoEspecial = new CalculadoraPreco() {
            @Override
            public double calcular(int diasAlugada) {
                return 5.0 + (diasAlugada * 2.0); // Preço especial
            }
            
            @Override
            public String getDescricao() {
                return "Especial";
            }
        };
        
        // Simulando uma fita com preço especial
        System.out.println("Nova regra criada: R$ 5,00 + R$ 2,00/dia");
        System.out.println("Preço para 3 dias: R$ " + String.format("%.2f", precoEspecial.calcular(3)));
        System.out.println("Preço para 7 dias: R$ " + String.format("%.2f", precoEspecial.calcular(7)));
        System.out.println();
    }
    
    private static void demonstrarExtensibilidade() {
        System.out.println("3. EXTENSIBILIDADE TOTAL:");
        
        // Testando diferentes estratégias
        CalculadoraPreco[] calculadoras = {
            new PrecoNormal(),
            new PrecoLancamento(), 
            new PrecoInfantil()
        };
        
        int dias = 4;
        for (CalculadoraPreco calc : calculadoras) {
            System.out.printf("Tipo %s (%d dias): R$ %.2f%n", 
                            calc.getDescricao(), dias, calc.calcular(dias));
        }
    }
}
