# Análise de Problemas de Design e Soluções Propostas

## Análise do Código Atual

O sistema atual da locadora que implementamos pode ser visto no [código base](/CODIGO_BASE.md) e na [branch](https://github.com/GuiMunizPB/MPS-LAB-REFACTOR/tree/base-uml-code). Esse código base apresenta limitações de design que violam os princípios SOLID, especialmente quando consideramos cenários de mudança de requisitos descritos nas perguntas de refatoração. 

---

## 1. Problema: Mudança de Formato do Extrato (String → HTML)

### **Pergunta:** O que acontece se extrato de um cliente deve agora retornar no formato HTML, ao invés de String?

### **Problema Identificado:**
O método `extrato()` na classe `Cliente` está rígido: gera String direto através de um `StringBuilder` que constrói o texto linha por linha. Se precisássemos retornar HTML, teríamos que:
- Reescrever todo o método `extrato()`
- Quebrar o código existente que espera String
- Violar o princípio **OCP (Open/Closed Principle)** - o código não está aberto para extensão, apenas para modificação

### **Solução Proposta:**
Separar a responsabilidade de formatação da lógica de cálculo através do padrão **Strategy**, implementação disponível na pasta [./locadora/formatacao/](src/main/java/com/locadora/formatacao/).

```java
// Interface para estrategias de formatação
public interface ExtratoFormatter {
    String formatarExtrato(String nomeCliente, List<Aluguel> alugueis, double valorTotal);
}

// Implementação para formato texto
public class ExtratoTextoFormatter implements ExtratoFormatter {
    @Override
    public String formatarExtrato(String nomeCliente, List<Aluguel> alugueis, double valorTotal) {
        // Lógica atual do extrato em texto
    }
}

// Implementação para HTML
public class ExtratoHtmlFormatter implements ExtratoFormatter {
    @Override
    public String formatarExtrato(String nomeCliente, List<Aluguel> alugueis, double valorTotal) {
        // Lógica para gerar HTML
    }
}

// Modificação na classe Cliente
public class Cliente {
    private ExtratoFormatter formatter = new ExtratoTextoFormatter(); 
    
    public String extrato() {
        return formatter.formatarExtrato(nome, alugueis, calcularValorTotal());
    }
    
    public void setExtratoFormatter(ExtratoFormatter formatter) {
        this.formatter = formatter;
    }
}
```

---

## 2. Problema: Mudança das Regras de Cálculo de Preço

### **Pergunta:** O que ocorre se as regras de cálculo e preço mudarem?

### **Problema Identificado:**
Atualmente o cálculo de preço está embutido no método `calcularValor()` da classe `Aluguel`, usando um `switch` baseado em `Fita.getCodigoDePreco()`. Qualquer mudança nas regras de preço força alteração direta neste método.

### **Violações de Design:**
- **OCP**: Novas regras de preço exigem modificação do código existente
- **SRP**: A classe `Aluguel` deveria focar em dados do aluguel, não em cálculos complexos

### **Solução Proposta:**
Extrair o cálculo para estratégias de precificação usando o padrão **Strategy**, implementação disponível na pasta [./locadora/preco/](src/main/java/com/locadora/preco/).

```java
// Interface para estrategias de preço
public interface CalculadoraPreco {
    double calcular(int diasAlugada);
}

// Implementações específicas
public class PrecoNormal implements CalculadoraPreco {
    @Override
    public double calcular(int diasAlugada) {
        double valor = 2.0;
        if (diasAlugada > 2) {
            valor += (diasAlugada - 2) * 1.5;
        }
        return valor;
    }
}

public class PrecoLancamento implements CalculadoraPreco {
    @Override
    public double calcular(int diasAlugada) {
        return diasAlugada * 3.0;
    }
}

public class PrecoInfantil implements CalculadoraPreco {
    @Override
    public double calcular(int diasAlugada) {
        double valor = 1.5;
        if (diasAlugada > 3) {
            valor += (diasAlugada - 3) * 1.5;
        }
        return valor;
    }
}

// Modificação na classe Fita
public class Fita {
    private CalculadoraPreco calculadoraPreco;
    
    public Fita(String titulo, int codigoDePreco) {
        this.titulo = titulo;
        this.calculadoraPreco = criarCalculadora(codigoDePreco);
    }
    
    private CalculadoraPreco criarCalculadora(int codigo) {
        return switch (codigo) {
            case NORMAL -> new PrecoNormal();
            case LANCAMENTO -> new PrecoLancamento();
            case INFANTIL -> new PrecoInfantil();
            default -> throw new IllegalArgumentException("Código inválido");
        };
    }
    
    public double calcularPreco(int diasAlugada) {
        return calculadoraPreco.calcular(diasAlugada);
    }
}

// Simplificação na classe Aluguel
public class Aluguel {
    public double calcularValor() {
        return fita.calcularPreco(diasAlugada);
    }
}
```

---

## 3. Problema: Classificação das Fitas Mudando Frequentemente

### **Pergunta:** Se classificação das fitas mudar toda semana?

### **Problema Identificado:**
Atualmente a `Fita` usa constantes fixas (`NORMAL = 0`, `LANCAMENTO = 1`, `INFANTIL = 2`). Mudanças semanais de classificação obrigariam:
- Alteração de código fonte
- Recompilação
- Nova implantação

### **Violações de Design:**
- **OCP**: Novas classificações exigem modificação do código
- Configuração hardcoded impossibilita mudanças dinâmicas

### **Solução Proposta:**
Transformar classificação em entidade configurável, implementação disponível na pasta [./locadora/configuracao/](src/main/java/com/locadora/configuracao/). :

```java
// Enum configurável para tipos
public enum TipoFita {
    NORMAL("Normal", new PrecoNormal()),
    LANCAMENTO("Lançamento", new PrecoLancamento()),
    INFANTIL("Infantil", new PrecoInfantil());
    
    private final String descricao;
    private final CalculadoraPreco calculadora;
    
    TipoFita(String descricao, CalculadoraPreco calculadora) {
        this.descricao = descricao;
        this.calculadora = calculadora;
    }
    
    public CalculadoraPreco getCalculadora() {
        return calculadora;
    }
}

// Configuração externa
public class RegistroTiposFita {
    private static final Map<String, CalculadoraPreco> tipos = new HashMap<>();
    
    static {
        carregarTiposDeArquivo(); // possivelmente um banco de dados
    }
    
    public static void registrarTipo(String nome, CalculadoraPreco calculadora) {
        tipos.put(nome, calculadora);
    }
    
    public static CalculadoraPreco obterCalculadora(String tipo) {
        return tipos.get(tipo);
    }
}

// Modificação na classe Fita
public class Fita {
    private final String titulo;
    private final String tipo; // ao invés de int
    private final CalculadoraPreco calculadora;
    
    public Fita(String titulo, String tipo) {
        this.titulo = titulo;
        this.tipo = tipo;
        this.calculadora = RegistroTiposFita.obterCalculadora(tipo);
    }
}
```

---

## 4. Problema: Esquema de Pontos Mudando Dinamicamente

### **Pergunta:** Se esquema de pontos de alugador puder mudar a qualquer hora?

### **Problema Identificado:**
No modelo base que implementamos, não criamos sistema de pontuação, mas se houvesse, provavelmente estaria embutido no método `extrato()` da classe `Cliente`. Qualquer mudança na regra de pontuação obrigaria alteração neste método.

### **Violações de Design:**
- **SRP**: Cliente não deveria ser responsável por calcular pontos
- **OCP**: Mudanças de regras exigiriam modificação do código

### **Solução Proposta:**
Extrair sistema de pontos para uma política independente, implementação disponível na pasta [./locadora/pontuacao/](src/main/java/com/locadora/pontuacao/).:

```java
// Interface para estratégias de pontuação
public interface PontuacaoStrategy {
    int calcularPontos(Aluguel aluguel);
}

// Implementação da regra atual
public class PontuacaoPadrao implements PontuacaoStrategy {
    @Override
    public int calcularPontos(Aluguel aluguel) {
        int pontos = 1; // ponto base
        
        // Bônus para lançamentos com mais de 1 dia
        if (aluguel.getFita().getTipo().equals("LANCAMENTO") && 
            aluguel.getDiasAlugada() > 1) {
            pontos++;
        }
        
        return pontos;
    }
}

// Implementação de regra promocional
public class PontuacaoPromocional implements PontuacaoStrategy {
    @Override
    public int calcularPontos(Aluguel aluguel) {
        // Dobro de pontos para todos os aluguéis
        return new PontuacaoPadrao().calcularPontos(aluguel) * 2;
    }
}

// Modificação na classe Cliente
public class Cliente {
    private PontuacaoStrategy pontuacaoStrategy = new PontuacaoPadrao();
    
    public void setPontuacaoStrategy(PontuacaoStrategy strategy) {
        this.pontuacaoStrategy = strategy;
    }
    
    public int calcularPontosFidelidade() {
        return alugueis.stream()
                      .mapToInt(pontuacaoStrategy::calcularPontos)
                      .sum();
    }
}

// Configuração externa de pontuação
public class ConfiguradorPontuacao {
    public static void aplicarRegra(Cliente cliente, String tipoRegra) {
        PontuacaoStrategy strategy = switch (tipoRegra) {
            case "PADRAO" -> new PontuacaoPadrao();
            case "PROMOCIONAL" -> new PontuacaoPromocional();
            default -> new PontuacaoPadrao();
        };
        cliente.setPontuacaoStrategy(strategy);
    }
}
```

---

## 🚀 Como Executar os Testes e Exemplos

### **Compilação do Sistema**
```bash
# Compilar todos os arquivos
find src -name "*.java" -exec javac -d build -cp build {} +
```

### **Sistema Principal**
```bash
# Sistema principal (simplificado)
java -cp build com.locadora.Locadora
```

### **Testes Específicos por Pergunta**
```bash
# Teste específico (pergunta 1: HTML vs String)
java -cp build com.locadora.testes.TesteFormatacaoExtrato

# Teste específico (pergunta 2: Cálculo de Preços)
java -cp build com.locadora.testes.TesteCalculoPrecos

# Teste específico (pergunta 3: Classificação Dinâmica)
java -cp build com.locadora.testes.TesteClassificacaoDinamica

# Teste específico (pergunta 4: Sistema de Pontuação)
java -cp build com.locadora.testes.TesteSistemaPontuacao
```

### **Executores Gerais**
```bash
# Todos os testes das 4 perguntas
java -cp build com.locadora.testes.ExecutorTestes

# Exemplo prático de uso do sistema
java -cp build com.locadora.exemplos.ExemploUsoSistema
```

### **Estrutura dos Testes**
- **`src/test/java/com/locadora/testes/`**: Testes específicos para cada pergunta
- **`src/test/java/com/locadora/exemplos/`**: Exemplos práticos de uso
- **`ExecutorTestes.java`**: Executa todos os testes das 4 perguntas automaticamente

---
