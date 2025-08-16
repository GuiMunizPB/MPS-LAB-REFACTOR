package com.locadora.testes;

import com.locadora.configuracao.*;
import com.locadora.preco.*;

/**
 * Teste que demonstra a solução para a Pergunta 3:
 * "Se classificação das fitas mudar toda semana?"
 *
 * PROBLEMA ORIGINAL: Constantes fixas obrigavam recompilação.
 */
public class TesteClassificacaoDinamica {
    
    public static void main(String[] args) {
        System.out.println("=== TESTE: CLASSIFICAÇÃO DINÂMICA DE FITAS ===\n");
        
        inicializarTipos();
        demonstrarConfiguracao();
        demonstrarMudancasSemRecompilacao();
        demonstrarNovosTipos();
    }
    
    private static void inicializarTipos() {
        System.out.println("1. INICIALIZANDO TIPOS NO SISTEMA:");
        
        // Registrando tipos originais
        RegistroTiposFita.registrarTipo("NORMAL", "Filme Normal", new PrecoNormal());
        RegistroTiposFita.registrarTipo("LANCAMENTO", "Lançamento", new PrecoLancamento());
        RegistroTiposFita.registrarTipo("INFANTIL", "Filme Infantil", new PrecoInfantil());
        
        System.out.println("Tipos básicos registrados");
        System.out.println();
    }
    
    private static void demonstrarConfiguracao() {
        System.out.println("2. CONFIGURAÇÃO ATUAL:");
        
        for (String tipo : RegistroTiposFita.listarTipos()) {
            String descricao = RegistroTiposFita.obterDescricao(tipo);
            CalculadoraPreco calc = RegistroTiposFita.obterCalculadora(tipo);
            System.out.printf("- %s: %s (3 dias = R$ %.2f)%n", 
                            tipo, descricao, calc.calcular(3));
        }
        System.out.println();
    }
    
    private static void demonstrarMudancasSemRecompilacao() {
        System.out.println("3. MUDANÇAS SEMANAIS SEM RECOMPILAÇÃO:");
        
        // Simulando mudança semanal - novo tipo
        System.out.println("Semana 1: Adicionando tipo PREMIUM");
        RegistroTiposFita.registrarTipo("PREMIUM", "Filme Premium", new CalculadoraPreco() {
            @Override
            public double calcular(int diasAlugada) {
                return diasAlugada * 4.0; // Mais caro que lançamento
            }
            
            @Override
            public String getDescricao() {
                return "Premium";
            }
        });
        
        // Simulando outra mudança
        System.out.println("Semana 2: Adicionando tipo CULT");
        RegistroTiposFita.registrarTipo("CULT", "Filme Cult", new CalculadoraPreco() {
            @Override
            public double calcular(int diasAlugada) {
                return 1.0 + (diasAlugada * 0.5); // Bem barato
            }
            
            @Override
            public String getDescricao() {
                return "Cult";
            }
        });
        
        System.out.println("✓ Tipos adicionados dinamicamente");
        System.out.println();
    }
    
    private static void demonstrarNovosTipos() {
        System.out.println("4. TIPOS DISPONÍVEIS APÓS MUDANÇAS:");
        
        String[] tipos = RegistroTiposFita.listarTipos();
        System.out.println("Total de tipos: " + tipos.length);
        
        for (String tipo : tipos) {
            if (tipo.equals("PREMIUM") || tipo.equals("CULT")) {
                CalculadoraPreco calc = RegistroTiposFita.obterCalculadora(tipo);
                System.out.printf("NOVO: %s - 5 dias: R$ %.2f%n", 
                                tipo, calc.calcular(5));
            }
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("CONCLUSÃO: Sistema totalmente configurável!");
        System.out.println("✓ Mudanças semanais sem recompilação");
        System.out.println("✓ Novos tipos em runtime");
        System.out.println("✓ Configuração externa possível");
        System.out.println("✓ Zero modificação de código core");
    }
}
