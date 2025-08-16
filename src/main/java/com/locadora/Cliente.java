package com.locadora;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Cliente {
    
    private final String nome;
    private final List<Aluguel> alugueis;
    
    /** 
     * @param nome 
     * @throws IllegalArgumentException 
    */
    public Cliente(String nome) {
        validarNome(nome);
        this.nome = nome;
        this.alugueis = new ArrayList<>();
    }
    
    /**
     * @return o nome do cliente
    */
    public String getNome() {
        return nome;
    }
    
    /**
     * @param aluguel 
     * @throws IllegalArgumentException 
    */
    public void adicionaAluguel(Aluguel aluguel) {
        if (aluguel == null) {
            throw new IllegalArgumentException("Aluguel não pode ser nulo");
        }
        alugueis.add(aluguel);
    }
    
    /**
     * @return uma lista de todos os alugueis do cliente
    */
    public List<Aluguel> getAlugueis() {
        return Collections.unmodifiableList(alugueis);
    }
    
    /**
     * @return um extrato dos alugueis do cliente
    */
    public String extrato() {
        StringBuilder resultado = new StringBuilder();
        
        resultado.append("Registro de Aluguéis para ").append(nome).append("\n");
        
        double valorTotal = 0.0;
        
        for (Aluguel aluguel : alugueis) {
            double valorAluguel = aluguel.calcularValor();
            
            resultado.append("\t")
                    .append(aluguel.getFita().getTitulo())
                    .append("\t")
                    .append(String.format("%.2f", valorAluguel))
                    .append("\n");
            
            valorTotal += valorAluguel;
        }
        
        resultado.append("Valor total devido: ")
                .append(String.format("%.2f", valorTotal))
                .append("\n");
        
        return resultado.toString();
    }
    
    /**
     * @return o valor total dos alugueis do cliente
    */
    public double calcularValorTotal() {
        return alugueis.stream()
                      .mapToDouble(Aluguel::calcularValor)
                      .sum();
    }

    /**
     * @return a quantidade de alugueis do cliente
    */
    public int getQuantidadeAlugueis() {
        return alugueis.size();
    }
    
    private void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do cliente não pode ser nulo ou vazio");
        }
    }
    
    @Override
    public String toString() {
        return String.format("Cliente{nome='%s', aluguéis=%d, valorTotal=%.2f}", 
                           nome, alugueis.size(), calcularValorTotal());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Cliente cliente = (Cliente) obj;
        return nome.equals(cliente.nome);
    }
    
    @Override
    public int hashCode() {
        return nome.hashCode();
    }
}
