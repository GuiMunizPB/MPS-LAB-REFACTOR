package com.locadora.configuracao;

import com.locadora.preco.CalculadoraPreco;
import java.util.HashMap;
import java.util.Map;

/**
 * Registry para tipos de fita configuráveis.
 */
public class RegistroTiposFita {
    
    private static final Map<String, CalculadoraPreco> tipos = new HashMap<>();
    private static final Map<String, String> descricoes = new HashMap<>();
    
    /**
     * @param nome 
     * @param descricao 
     * @param calculadora 
    */
    public static void registrarTipo(String nome, String descricao, CalculadoraPreco calculadora) {
        tipos.put(nome.toUpperCase(), calculadora);
        descricoes.put(nome.toUpperCase(), descricao);
    }
    
    /**
     * @param tipo 
     * @return calculadora correspondente
     * @throws IllegalArgumentException 
    */
    public static CalculadoraPreco obterCalculadora(String tipo) {
        CalculadoraPreco calculadora = tipos.get(tipo.toUpperCase());
        if (calculadora == null) {
            throw new IllegalArgumentException("Tipo de fita não encontrado: " + tipo);
        }
        return calculadora;
    }
    
    /**
     * @param tipo 
     * @return descrição do tipo
     */
    public static String obterDescricao(String tipo) {
        return descricoes.getOrDefault(tipo.toUpperCase(), "Desconhecido");
    }
    
    /**
     * @param tipo 
     * @return true se o tipo existir
     */
    public static boolean existeTipo(String tipo) {
        return tipos.containsKey(tipo.toUpperCase());
    }
    
    /**
     * Lista todos os tipos registrados.
     * 
     * @return array com nomes dos tipos
     */
    public static String[] listarTipos() {
        return tipos.keySet().toArray(new String[0]);
    }
    
    /**
     * @param tipo 
     * @return true se o tipo foi removido
     */
    public static boolean removerTipo(String tipo) {
        CalculadoraPreco removida = tipos.remove(tipo.toUpperCase());
        descricoes.remove(tipo.toUpperCase());
        return removida != null;
    }
}
