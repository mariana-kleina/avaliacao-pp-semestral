# ☕ Avaliação Semestral - Padrões de Projeto em Java

## 🎯 Objetivo

Este repositório é um projeto acadêmico (Avaliação Semestral) focado na implementação prática de Padrões de Projeto (Design Patterns) utilizando a linguagem Java.

O objetivo é demonstrar a correta aplicação e os benefícios de padrões de criação e comportamentais em cenários específicos.

---

## 📁 Estrutura do Projeto

O projeto é dividido em duas questões, onde cada uma implementa um padrão de projeto diferente:

### 1. Questão 1: Padrão *Factory Method*

Esta pasta (`/scr/questao1`) demonstra o padrão **Factory Method**.

* **Problema:** Um sistema de logística precisa gerar diferentes tipos de relatórios (Diário e Semanal), que possuem fontes de dados e formatos distintos.
* **Solução:** Foi usada uma "Fábrica" abstrata (`FabricaDeRelatorios`) que define um método para criar um relatório (`criarRelatorio()`). As fábricas concretas (`FabricaRelatorioDiario` e `FabricaRelatorioSemanal`) decidem qual classe de relatório (`RelatorioDiario` ou `RelatorioSemanal`) instanciar.
* **Arquivos Principais:**
    * `FabricaDeRelatorios.java` (A Fábrica Abstrata)
    * `FabricaRelatorioDiario.java` (Fábrica Concreta)
    * `FabricaRelatorioSemanal.java` (Fábrica Concreta)
    * `Relatorio.java` (A Interface do Produto)
    * `RelatorioDiario.java` (Produto Concreto)
    * `RelatorioSemanal.java` (Produto Concreto)
    * `Main.java` (Cliente)

### 2. Questão 2: Padrão *Strategy*

Esta pasta (`/scr/questao2`) demonstra o padrão **Strategy**.

* **Problema:** Um sistema financeiro precisa analisar o perfil de risco de um cliente. O algoritmo para essa análise pode mudar (Conservador, Moderado, Agressivo) dependendo do contexto ou do consultor.
* **Solução:** Foi usado o padrão Strategy para encapsular cada algoritmo de cálculo em sua própria classe. A classe principal (`AnalisadorDeRisco`) pode ter sua estratégia de cálculo trocada dinamicamente em tempo de execução.
* **Arquivos Principais:**
    * `CalculoRiscoStrategy.java` (A Interface da Estratégia)
    * `StrategyAgressiva.java` (Estratégia Concreta)
    * `StrategyModerada.java` (Estratégia Concreta)
    * `StrategyConservadora.java` (Estratégia Concreta)
    * `AnalisadorDeRisco.java` (O Contexto)
    * `Main.java` (Cliente)

---

## 🚀 Como Executar o Projeto

Como o projeto é em Java puro e não utiliza ferramentas de build (como Maven ou Gradle), você pode compilá-lo e executá-lo diretamente pelo terminal.

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/mariana-kleina/avaliacao-pp-semestral.git](https://github.com/mariana-kleina/avaliacao-pp-semestral.git)
    ```

2.  **Navegue até a pasta do projeto:**
    ```bash
    cd avaliacao-pp-semestral
    ```

3.  **Para executar a Questão 1 (Factory Method):**
    ```bash
    # Navegue até a pasta da questão 1
    cd src/questao1
    
    # Compile todos os arquivos .java
    javac *.java
    
    # Execute a classe Main (indicando o pacote)
    java questao1.Main
    ```
    *Saída esperada:*
    ```
    Iniciando sistema de logística...
    Gerando Relatório Diário:
     - Fonte de dados: Banco Operacional
     - Métricas: Entregas do dia, Status da frota
     - Formato: PDF Simples
    ------------------------------------
    Gerando Relatório Semanal:
     - Fonte de dados: Data Warehouse (DW)
     - Métricas: KPIs consolidados, Eficiência operacional
     - Formato: Dashboard Web Interativo
    ------------------------------------
    ```

4.  **Para executar a Questão 2 (Strategy):**
    ```bash
    # Volte para a raiz (src) e entre na pasta da questão 2
    cd ../questao2 
    
    # Compile todos os arquivos .java
    javac *.java
    
    # Execute a classe Main (indicando o pacote)
    java questao2.Main
    ```
    *Saída esperada:*
    ```
    Iniciando análise de perfil...
    Calculando com ESTRATÉGIA MODERADA para: Cliente A (Jovem, Alta renda)
    Resultado da Análise: Perfil Moderado (50% Ações, 50% Renda Fixa)
    
    >>> Consultor trocou a estratégia para Agressiva.
    
    Iniciando análise de perfil...
    Calculando com ESTRATÉGIA AGRESSIVA para: Cliente A (Jovem, Alta renda)
    Resultado da Análise: Perfil Agressivo (90% Ações, 10% Renda Fixa)
    
    >>> Consultor trocou a estratégia para Conservadora.
    
    Iniciando análise de perfil...
    Calculando com ESTRATÉGIA CONSERVADORA para: Cliente B (Meia-idade, Perto da aposentadoria)
    Resultado da Análise: Perfil Conservador (10% Ações, 90% Renda Fixa)
    ```
