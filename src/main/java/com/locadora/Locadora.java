
package com.locadora;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Locadora {
    
    private final List<Cliente> clientes;
    
    public Locadora() {
        this.clientes = new ArrayList<>();
    }

    /**
     * @param cliente
     * @throws IllegalArgumentException
     * @throws IllegalStateException
    */

    public void adicionarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não pode ser nulo");
        }
        
        if (buscarCliente(cliente.getNome()).isPresent()) {
            throw new IllegalStateException("Cliente já existe: " + cliente.getNome());
        }
        
        clientes.add(cliente);
    }
    
    /**  
     * @param nome 
     * @return um cliente, se encontrado
    */
   
    public Optional<Cliente> buscarCliente(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return Optional.empty();
        }
        
        return clientes.stream()
                      .filter(cliente -> cliente.getNome().equalsIgnoreCase(nome.trim()))
                      .findFirst();
    }
        
    /** 
     * @return string com o relatório
    */
    public String gerarRelatorioGeral() {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("=== RELATÓRIO GERAL DA LOCADORA ===\n");
        relatorio.append("Total de clientes: ").append(clientes.size()).append("\n\n");
        
        if (clientes.isEmpty()) {
            relatorio.append("Nenhum cliente cadastrado.\n");
        } else {
            for (Cliente cliente : clientes) {
                relatorio.append("Cliente: ").append(cliente.getNome()).append("\n");
                relatorio.append("Aluguéis: ").append(cliente.getQuantidadeAlugueis()).append("\n");
                relatorio.append("Valor total: R$ ").append(String.format("%.2f", cliente.calcularValorTotal())).append("\n");
                relatorio.append("-".repeat(40)).append("\n");
            }
        }
        
        return relatorio.toString();
    }
    
    /**
     * Testes
    */
    private void executarExemplo() {
        System.out.println("=== SISTEMA DE LOCADORA DE VÍDEOS ===\n");
        
        // Algumas fitas
        Fita fita1 = new Fita("K-POP Demons Hunters", Fita.INFANTIL);
        Fita fita2 = new Fita("Fantastic Four", Fita.LANCAMENTO);
        Fita fita3 = new Fita("Casablanca", Fita.NORMAL);
        
        // Alguns clientes
        Cliente cliente1 = new Cliente("Jones");
        Cliente cliente2 = new Cliente("Maria");

        // Alguns alugueis
        cliente1.adicionaAluguel(new Aluguel(fita1, 3));
        cliente1.adicionaAluguel(new Aluguel(fita2, 2));
        
        cliente2.adicionaAluguel(new Aluguel(fita3, 5));
        cliente2.adicionaAluguel(new Aluguel(fita1, 1));
        
        // Adicionando clientes
        adicionarCliente(cliente1);
        adicionarCliente(cliente2);
        
        // Exibindo extratos
        System.out.println(cliente1.extrato());
        System.out.println("\n" + "=".repeat(50) + "\n");
        System.out.println(cliente2.extrato());
        System.out.println("\n" + "=".repeat(50) + "\n");
        
        // Relatorio geral
        System.out.println(gerarRelatorioGeral());
    }
    
    /**
     * Método principal da aplicação.
     * @param args 
    */
    public static void main(String[] args) {
        try {
            Locadora locadora = new Locadora();
            locadora.executarExemplo();
        } catch (Exception e) {
            System.err.println("Erro na execução do sistema: " + e.getMessage());
            e.printStackTrace();
        }
    }
}