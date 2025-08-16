package com.locadora;

import com.locadora.preco.*;

public class Fita {
    
    public static final int NORMAL = 0;
    public static final int LANCAMENTO = 1;
    public static final int INFANTIL = 2;
    
    private final String titulo;
    private int codigoDePreco;
    private CalculadoraPreco calculadoraPreco;
    
    /**
     * @param titulo 
     * @param codigoDePreco 
     * @throws IllegalArgumentException 
     * @throws IllegalArgumentException 
    */
    public Fita(String titulo, int codigoDePreco) {
        validarTitulo(titulo);
        validarCodigoDePreco(codigoDePreco);
        
        this.titulo = titulo;
        this.codigoDePreco = codigoDePreco;
        this.calculadoraPreco = criarCalculadora(codigoDePreco);
    }
    
    /**  
     * @return o titulo da fita
    */
    public String getTitulo() {
        return titulo;
    }
    
    /**
     * @return o codigo de preco
     */
    public int getCodigoDePreco() {
        return codigoDePreco;
    }
    
    /** 
     * @param codigoDePreco 
     * @throws IllegalArgumentException 
     */
    public void setCodigoDePreco(int codigoDePreco) {
        validarCodigoDePreco(codigoDePreco);
        this.codigoDePreco = codigoDePreco;
        this.calculadoraPreco = criarCalculadora(codigoDePreco);
    }
    
    /**
     * @param diasAlugada 
     * @return valor do aluguel
    */
    public double calcularPreco(int diasAlugada) {
        return calculadoraPreco.calcular(diasAlugada);
    }
    
    /**
     * @param codigo
     * @return calculadora de preço correspondente
     */
    private CalculadoraPreco criarCalculadora(int codigo) {
        return switch (codigo) {
            case NORMAL -> new PrecoNormal();
            case LANCAMENTO -> new PrecoLancamento();
            case INFANTIL -> new PrecoInfantil();
            default -> throw new IllegalArgumentException("Código de preço inválido: " + codigo);
        };
    }
    
    private void validarTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser nulo ou vazio");
        }
    }
    
    private void validarCodigoDePreco(int codigoDePreco) {
        if (codigoDePreco < NORMAL || codigoDePreco > INFANTIL) {
            throw new IllegalArgumentException("Código de preço inválido. Deve ser NORMAL (0), LANCAMENTO (1) ou INFANTIL (2)");
        }
    }
    
    @Override
    public String toString() {
        String tipoFita = switch (codigoDePreco) {
            case NORMAL -> "Normal";
            case LANCAMENTO -> "Lançamento";
            case INFANTIL -> "Infantil";
            default -> "Desconhecido";
        };
        
        return String.format("Fita{titulo='%s', tipo=%s}", titulo, tipoFita);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Fita fita = (Fita) obj;
        return codigoDePreco == fita.codigoDePreco && titulo.equals(fita.titulo);
    }
    
    @Override
    public int hashCode() {
        return titulo.hashCode() * 31 + codigoDePreco;
    }
}
