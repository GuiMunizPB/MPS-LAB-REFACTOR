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
     * Método principal da aplicação.
     * Sistema básico sem exemplos - exemplos movidos para testes.
     * @param args argumentos da linha de comando
    */
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE LOCADORA DE VÍDEOS ===");
        System.out.println("Sistema inicializado com sucesso!");
        System.out.println("Para ver exemplos e demonstrações, execute os testes em src/test/");
    }
}
