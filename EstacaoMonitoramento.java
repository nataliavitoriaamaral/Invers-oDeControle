import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Padrão observer - interface
interface Observer {
    // O sujeito avisará os observadores quando tiver uma modificação em qualquer um dos sensores
    void update(Sensor sensorQueMudou);
}

abstract class Sensor {
    private String local;
    // Lista de observadores inscritos neste sensor específico
    private List<Observer> observers = new ArrayList<>();

    public Sensor(String local) {
        this.local = local;
    }

    public String getLocal() { return local; }

    public abstract String getTipoDado();
    public abstract String getUnidadeMedida();
    public abstract double getValorAtual();

    public void addObserver(Observer observer) { 
        observers.add(observer); 
    }
    
    public void removeObserver(Observer observer) { 
        observers.remove(observer); 
    }
// O Método percorre a lista de interessado e executa o callback (método update) em cada um deles, passando o próprio sensor
    protected void notificarObservers() {
        for (Observer obs : observers) {
            obs.update(this); 
        }
    }
}

// Implementações dos sensores
class SensorTemperatura extends Sensor {
    private double temperatura;

    public SensorTemperatura(String local) { super(local); }
    
    @Override public String getTipoDado() { return "Temperatura"; }
    @Override public String getUnidadeMedida() { return "°C"; }
    @Override public double getValorAtual() { return this.temperatura; }

    public void setTemperatura(double temp) {
        this.temperatura = temp;
        notificarObservers(); 
    }
}

class SensorPh extends Sensor {
    private double ph;

    public SensorPh(String local) { super(local); }
    
    @Override public String getTipoDado() { return "pH"; }
    @Override public String getUnidadeMedida() { return ""; }
    @Override public double getValorAtual() { return this.ph; }

    public void setPh(double ph) {
        this.ph = ph;
        notificarObservers(); 
    }
}

// Universidades
class Universidade implements Observer {
    private String nome;

    public Universidade(String nome) {
        this.nome = nome;
    }

    // [EXECUÇÃO DO CALLBACK] O Sensor chama este método.
    // A Universidade então pega os dados do sensor de interesse por meio dos getters e setters
    @Override
    public void update(Sensor sensor) {
        System.out.printf("A universidade %s foi notificada: %s em %s mudou para %.1f%s%n",
            this.nome,
            sensor.getTipoDado(),
            sensor.getLocal(),
            sensor.getValorAtual(), 
            sensor.getUnidadeMedida()
        );
    }
}

public class EstacaoMonitoramento {
    private String local;
    private Map<String, Sensor> sensores = new HashMap<>();

    public EstacaoMonitoramento(String local) {
        this.local = local;
    }

    // Inversão de controle
    // O controle de instanciar o sensor foi retirado. 
    // Agora a Estação apenas recebe os sensores de fora 
    public void adicionarSensor(Sensor sensor) {
        this.sensores.put(sensor.getTipoDado(), sensor);
    }

    public Sensor getSensor(String tipoDado) {
        return sensores.get(tipoDado);
    }
}