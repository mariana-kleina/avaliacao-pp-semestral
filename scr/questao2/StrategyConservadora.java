package questao2;

public class StrategyConservadora implements CalculoRiscoStrategy {

    @Override
    public String calcular(String dadosCliente) {
        System.out.println("Calculando com ESTRATÉGIA CONSERVADORA para: " + dadosCliente);
        String perfil = "Perfil Conservador (10% Ações, 90% Renda Fixa)";
        return perfil;
    }
}