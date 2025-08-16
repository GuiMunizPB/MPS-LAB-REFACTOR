package com.locadora.testes;

import com.locadora.*;
import com.locadora.pontuacao.*;
import com.locadora.configuracao.*;

/**
 * Teste que demonstra a solução para a Pergunta 4:
 * "Se esquema de pontos de alugador puder mudar a qualquer hora?"
 * 
 * PROBLEMA ORIGINAL: Regras de pontos estariam presas ao extrato.
 */
public class TesteSistemaPontuacao {
    
    public static void main(String[] args) {
        System.out.println("=== TESTE: SISTEMA DE PONTUAÇÃO FLEXÍVEL ===\n");
        
        inicializarEstrategias();
        demonstrarPontuacaoPadrao();
        demonstrarMudancaRuntime();
        demonstrarNovasEstrategias();
    }
    
    private static void inicializarEstrategias() {
        System.out.println("1. INICIALIZANDO ESTRATÉGIAS DE PONTUAÇÃO:");
        
        ConfiguradorPontuacao.registrarEstrategia("PADRAO", new PontuacaoPadrao());
        ConfiguradorPontuacao.registrarEstrategia("PROMOCIONAL", new PontuacaoPromocional());
        
        System.out.println("✓ Estratégias básicas registradas");
        System.out.println();
    }
    
    private static void demonstrarPontuacaoPadrao() {
        System.out.println("2. PONTUAÇÃO PADRÃO DO CLIENTE:");
        
        Fita lancamento = new Fita("Blockbuster", Fita.LANCAMENTO);
        Fita normal = new Fita("Filme Normal", Fita.NORMAL);
        
        Cliente cliente = new Cliente("João Pontos");
        cliente.adicionaAluguel(new Aluguel(lancamento, 2)); // Deve dar bônus
        cliente.adicionaAluguel(new Aluguel(normal, 3));
        
        System.out.println("Cliente usa pontuação promocional por padrão (conforme pergunta)");
        System.out.printf("Pontos ganhos: %d%n", cliente.calcularPontosFidelidade());
        System.out.println();
    }
    
    private static void demonstrarMudancaRuntime() {
        System.out.println("3. MUDANÇA DE ESTRATÉGIA EM RUNTIME:");
        
        Fita lancamento = new Fita("Absolute Filme", Fita.LANCAMENTO);
        Cliente cliente = new Cliente("Thaís Runtime");
        cliente.adicionaAluguel(new Aluguel(lancamento, 3));
        
        // Testando diferentes estratégias
        String[] estrategias = {"PROMOCIONAL", "PADRAO"};
        
        for (String estrategia : estrategias) {
            ConfiguradorPontuacao.aplicarEstrategia(cliente, estrategia);
            System.out.printf("Estratégia %s: %d pontos%n", 
                            estrategia, cliente.calcularPontosFidelidade());
        }
        System.out.println();
    }
    
    private static void demonstrarNovasEstrategias() {
        System.out.println("4. CRIANDO NOVA ESTRATÉGIA EM RUNTIME:");
        
        // Nova estratégia: pontos triplos
        PontuacaoStrategy pontosTriplos = new PontuacaoStrategy() {
            @Override
            public int calcularPontos(Aluguel aluguel) {
                PontuacaoStrategy padrao = new PontuacaoPadrao();
                return padrao.calcularPontos(aluguel) * 3; // Triplo dos pontos
            }
            
            @Override
            public String getDescricao() {
                return "Pontos Triplos (Mega Promoção)";
            }
        };
        
        // Registrando nova estratégia
        ConfiguradorPontuacao.registrarEstrategia("TRIPLOS", pontosTriplos);
        
        // Testando
        Cliente cliente = new Cliente("Marcelo Triplos");
        Fita fita = new Fita("One Piece", Fita.LANCAMENTO);
        cliente.adicionaAluguel(new Aluguel(fita, 2));
        
        ConfiguradorPontuacao.aplicarEstrategia(cliente, "TRIPLOS");
        System.out.printf("Nova estratégia TRIPLOS: %d pontos%n", 
                        cliente.calcularPontosFidelidade());
        
        System.out.println("\nEstratégias disponíveis:");
        for (String estrategia : ConfiguradorPontuacao.listarEstrategias()) {
            System.out.println("- " + estrategia);
        }
    }
}
