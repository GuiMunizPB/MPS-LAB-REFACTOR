package com.locadora;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.locadora.formatacao.*;
import com.locadora.pontuacao.*;

public class Cliente {
    
    private final String nome;
    private final List<Aluguel> alugueis;
    private ExtratoFormatter extratoFormatter;
    private PontuacaoStrategy pontuacaoStrategy;
    
    /** 
     * @param nome 
     * @throws IllegalArgumentException 
    */
    public Cliente(String nome) {
        validarNome(nome);
        this.nome = nome;
        this.alugueis = new ArrayList<>();
        this.extratoFormatter = new ExtratoHtmlFormatter(); // Usa HTML por padrão (conforme pergunta)
        this.pontuacaoStrategy = new PontuacaoPromocional(); // Usa promocional por padrão (conforme pergunta)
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
        return extratoFormatter.formatarExtrato(nome, alugueis, calcularValorTotal());
    }
    
    /**
     * @param formatter o novo formatador
     */
    public void setExtratoFormatter(ExtratoFormatter formatter) {
        if (formatter != null) {
            this.extratoFormatter = formatter;
        }
    }
    
    /**
     * @param strategy a nova estratégia de pontuação
     */
    public void setPontuacaoStrategy(PontuacaoStrategy strategy) {
        if (strategy != null) {
            this.pontuacaoStrategy = strategy;
        }
    }
    
    /**
     * @return total de pontos de fidelidade
     */
    public int calcularPontosFidelidade() {
        return alugueis.stream()
                      .mapToInt(pontuacaoStrategy::calcularPontos)
                      .sum();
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
