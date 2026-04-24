public class Main {
    public static void main(String[] args) {
        
        // Instanciando as Estações 
        EstacaoMonitoramento manaus = new EstacaoMonitoramento("Manaus");
        EstacaoMonitoramento leste = new EstacaoMonitoramento("Fronteira Leste");

        // Instanciando os Sensores 
        SensorTemperatura tempManaus = new SensorTemperatura("Manaus");
        SensorPh phManaus = new SensorPh("Manaus");
        SensorTemperatura tempLeste = new SensorTemperatura("Fronteira Leste");

    
        // Acoplando os sensores nas estações
        manaus.adicionarSensor(tempManaus);
        manaus.adicionarSensor(phManaus);
        leste.adicionarSensor(tempLeste);

        // Instanciando Observadores 
        Universidade ita = new Universidade("ITA");
        Universidade unifesp = new Universidade("Unifesp");


        tempManaus.addObserver(ita); // Ita deseja ver a temperatura de Manaus
        tempLeste.addObserver(ita);  // Ita deseja ver a temperatura da Fronteira Leste
        phManaus.addObserver(unifesp);  // Unifesp deseja ver o pH de Manaus

        
        System.out.println("--- Início do Monitoramento ---");
        
        // Quando alteramos o valor, o sensor internamente chama notificarObservers(),
        // que por sua vez executa o callback update() na Universidade.
        tempManaus.setTemperatura(34.2);
        phManaus.setPh(6.8);
        tempLeste.setTemperatura(28.5);
    }
}