package com.locadora;

public class Aluguel {
    
    private final Fita fita;
    private final int diasAlugada;
    
    /**
     * @param fita
     * @param diasAlugada 
     * @throws IllegalArgumentException
     * @throws IllegalArgumentException 
    */

    public Aluguel(Fita fita, int diasAlugada) {
        validarFita(fita);
        validarDiasAlugada(diasAlugada);
        
        this.fita = fita;
        this.diasAlugada = diasAlugada;
    }
    
    /**
     * @return a fita do aluguel
    */
    public Fita getFita() {
        return fita;
    }
    
    /**
     * @return os dias de aluguel
    */
    public int getDiasAlugada() {
        return diasAlugada;
    }
    
    /**
     * @return o valor do aluguel
    */
    public double calcularValor() {
        double valor = 0.0;
        
        switch (fita.getCodigoDePreco()) {
            case Fita.NORMAL:
                valor = 2.0;
                if (diasAlugada > 2) {
                    valor += (diasAlugada - 2) * 1.5;
                }
                break;
                
            case Fita.LANCAMENTO:
                valor = diasAlugada * 3.0;
                break;
                
            case Fita.INFANTIL:
                valor = 1.5;
                if (diasAlugada > 3) {
                    valor += (diasAlugada - 3) * 1.5;
                }
                break;
        }
        
        return valor;
    }
        
    private void validarFita(Fita fita) {
        if (fita == null) {
            throw new IllegalArgumentException("Fita não pode ser nula");
        }
    }
    
    private void validarDiasAlugada(int diasAlugada) {
        if (diasAlugada <= 0) {
            throw new IllegalArgumentException("Dias de aluguel deve ser maior que zero");
        }
    }
    
    @Override
    public String toString() {
        return String.format("Aluguel{fita=%s, dias=%d, valor=%.2f}", 
                           fita.getTitulo(), diasAlugada, calcularValor());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Aluguel aluguel = (Aluguel) obj;
        return diasAlugada == aluguel.diasAlugada && fita.equals(aluguel.fita);
    }
    
    @Override
    public int hashCode() {
        return fita.hashCode() * 31 + diasAlugada;
    }
}