package com.locadora.testes;

/**
 * Executor principal de todos os testes do sistema.
 */
public class ExecutorTestes {
    
    public static void main(String[] args) {
        System.out.println("EXECUTANDO TODOS OS TESTES DO SISTEMA REFATORADO\n");
        
        executarTeste("PERGUNTA 1: Formatação HTML", () -> TesteFormatacaoExtrato.main(new String[]{}));
        executarTeste("PERGUNTA 2: Cálculo de Preços", () -> TesteCalculoPrecos.main(new String[]{}));
        executarTeste("PERGUNTA 3: Classificação Dinâmica", () -> TesteClassificacaoDinamica.main(new String[]{}));
        executarTeste("PERGUNTA 4: Sistema de Pontuação", () -> TesteSistemaPontuacao.main(new String[]{}));
        
        System.out.println("\nRESUMO DOS TESTES:");
        System.out.println("Formatação extensível (HTML/Texto)");
        System.out.println("Cálculos de preço flexíveis");
        System.out.println("Tipos de fita configuráveis");
        System.out.println("Pontuação modificável em runtime");
    }
    
    private static void executarTeste(String nome, Runnable teste) {
        System.out.println("🔄 Executando: " + nome);
        System.out.println("═".repeat(80));
        
        try {
            teste.run();
            System.out.println("✅ " + nome + " - CONCLUÍDO COM SUCESSO!\n");
        } catch (Exception e) {
            System.out.println("❌ " + nome + " - ERRO: " + e.getMessage() + "\n");
        }
        
        System.out.println("═".repeat(80) + "\n");
    }
}
