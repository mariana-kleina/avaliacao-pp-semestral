package questao2;

public class Main {
    
    public static void main(String[] args) {
        
        String clienteA = "Cliente A (Jovem, Alta renda)";
        String clienteB = "Cliente B (Meia-idade, Perto da aposentadoria)";

        // Inicia com estratégia moderada
        AnalisadorDeRisco analisador = new AnalisadorDeRisco(new StrategyModerada());
        analisador.analisarPerfil(clienteA);
        
        // Troca dinamicamente para Agressiva
        System.out.println(">>> Consultor trocou a estratégia para Agressiva.");
        analisador.setStrategy(new StrategyAgressiva());
        analisador.analisarPerfil(clienteA);
        
        // Troca dinamicamente para Conservadora
        System.out.println(">>> Consultor trocou a estratégia para Conservadora.");
        analisador.setStrategy(new StrategyConservadora());
        analisador.analisarPerfil(clienteB);
    }
}