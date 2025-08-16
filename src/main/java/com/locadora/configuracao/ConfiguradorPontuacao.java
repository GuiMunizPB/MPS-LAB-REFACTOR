package com.locadora.configuracao;

import com.locadora.pontuacao.PontuacaoStrategy;
import com.locadora.Cliente;
import java.util.HashMap;
import java.util.Map;

/**
 * Configurador para aplicar diferentes estratégias de pontuação.
 * Permite mudanças dinâmicas nas regras de pontuação.
 */
public class ConfiguradorPontuacao {
    
    private static final Map<String, PontuacaoStrategy> estrategias = new HashMap<>();
    
    /**
     * @param nome 
     * @param strategy 
    */
    public static void registrarEstrategia(String nome, PontuacaoStrategy strategy) {
        estrategias.put(nome.toUpperCase(), strategy);
    }
    
    /**
     * @param cliente 
     * @param nomeEstrategia 
     * @throws IllegalArgumentException 
    */
    public static void aplicarEstrategia(Cliente cliente, String nomeEstrategia) {
        PontuacaoStrategy strategy = estrategias.get(nomeEstrategia.toUpperCase());
        if (strategy == null) {
            throw new IllegalArgumentException("Estratégia não encontrada: " + nomeEstrategia);
        }
        cliente.setPontuacaoStrategy(strategy);
    }
    
    /**
     * @return array com nomes das estratégias
    */
    public static String[] listarEstrategias() {
        return estrategias.keySet().toArray(new String[0]);
    }
    
    /**
     * @param nome 
     * @return true se a estratégia existir
    */
    public static boolean existeEstrategia(String nome) {
        return estrategias.containsKey(nome.toUpperCase());
    }
}
