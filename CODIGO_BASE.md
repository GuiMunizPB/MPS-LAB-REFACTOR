# Código Base para o UML Inicial da Locadora (Ainda sem refatorar com as perguntas propostas)

# Locadora.java

```java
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

```

# Cliente.java

```java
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

```

# Aluguel.java

```java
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

```

# Fita.java

```java
package com.locadora;

public class Fita {
    
    public static final int NORMAL = 0;
    public static final int LANCAMENTO = 1;
    public static final int INFANTIL = 2;
    
    private final String titulo;
    private int codigoDePreco;
    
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

```