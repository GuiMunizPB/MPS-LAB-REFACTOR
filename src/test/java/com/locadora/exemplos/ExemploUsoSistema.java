package com.locadora.exemplos;

import com.locadora.*;
import com.locadora.formatacao.*;

/**
 * Exemplo prático de uso do sistema de locadora refatorado.
*/
public class ExemploUsoSistema {
    
    public static void main(String[] args) {
        System.out.println("=== EXEMPLO PRÁTICO DO SISTEMA REFATORADO ===\n");
        
        criarCenarioReal();
    }
    
    private static void criarCenarioReal() {
        // Criando locadora
        Locadora locadora = new Locadora();
        
        // Criando fitas variadas
        Fita[] fitas = {
            new Fita("Matrix", Fita.NORMAL),
            new Fita("Fantastic Four", Fita.LANCAMENTO),
            new Fita("K-POP Demon Hunters", Fita.INFANTIL),
            new Fita("Casablanca", Fita.NORMAL)
        };
        
        // Criando clientes
        Cliente cliente1 = new Cliente("Jones");
        Cliente cliente2 = new Cliente("Maria");
        
        // Cliente 1: Família com criança
        cliente1.adicionaAluguel(new Aluguel(fitas[2], 3)); // KPOP DEMON HUNTERS- 3 dias
        cliente1.adicionaAluguel(new Aluguel(fitas[1], 1)); // Fantastic Four - 1 dia
        
        // Cliente 2: Cinéfilo
        cliente2.adicionaAluguel(new Aluguel(fitas[0], 5)); // Matrix - 5 dias  
        cliente2.adicionaAluguel(new Aluguel(fitas[3], 2)); // Casablanca - 2 dias
        
        // Configurando cliente 2 para texto (extrato em string)
        cliente2.setExtratoFormatter(new ExtratoTextoFormatter());
        
        // Adicionando cliente na locadora
        locadora.adicionarCliente(cliente1);
        locadora.adicionarCliente(cliente2);
        
        // Exibindo resultados
        System.out.println("CLIENTE 1 (Jones) - Formato HTML padrão:");
        String extratoHtml = cliente1.extrato();
        System.out.println("Extrato em HTML gerado (primeiras linhas):");
        System.out.println(extratoHtml.split("\n")[0]);
        System.out.println(extratoHtml.split("\n")[6]); 
        System.out.println("...");
        System.out.printf("Pontos de fidelidade: %d%n", cliente1.calcularPontosFidelidade());
        System.out.printf("Valor total: R$ %.2f%n", cliente1.calcularValorTotal());
        
        System.out.println("\n" + "-".repeat(50) + "\n");
        
        System.out.println("CLIENTE 2 (Maria) - Formato texto:");
        System.out.println(cliente2.extrato());
        System.out.printf("Pontos de fidelidade: %d%n", cliente2.calcularPontosFidelidade());
        
        System.out.println("\n" + "-".repeat(50) + "\n");
        
        System.out.println("RELATÓRIO GERAL DA LOCADORA:");
        System.out.println(locadora.gerarRelatorioGeral());
    }
}
