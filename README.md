# Plataforma de Coleta de Dados: Monitoramento Ambiental da Amazônia

Este projeto simula um sistema de monitoramento ambiental na região Amazônica. O código foi desenvolvido como uma atividade prática focada em Design de Software e Arquitetura, aplicando conceitos de Orientação a Objetos, **Padrão Observer** e **Inversão de Controle (IoC)**.

## Objetivo
Criar um sistema de notificação escalável onde bases físicas de monitoramento coletam dados (temperatura, pH, etc.) e notificam automaticamente as instituições de pesquisa (Universidades) inscritas, evitando alto acoplamento e mantendo o código fechado para modificação e aberto para extensão (Open/Closed Principle).

## Arquitetura e Padrões Aplicados

### O Padrão Observer e Callbacks (Modelo Pull)
Foi implementado o padrão Observer utilizando o **Pull Model com Passagem de Contexto**.
* **Como funciona:** Quando um Sensor (Subject) registra uma mudança, ele dispara um gatilho (notificarObservers()). Este gatilho executa o **Callback** (o método update()) em todos os observadores inscritos.
O update() recebe como parâmetro a referência do próprio sensor que mudou. Assim, a universidade não recebe um pacote de dados, mas sim a liberdade de "puxar" dinamicamente os dados que precisa, utilizando polimorfismo. 

### Inversão de Controle (IoC) 
Na versão inicial do projeto, a classe EstacaoMonitoramento era responsável por criar instâncias rígidas dos seus sensores no próprio construtor (new SensorTemperatura()), criando um forte acoplamento.
Para solucionar isso, o controle de criação foi invertido. A estação agora é iniciada vazia e atua como um hub. Os sensores são instanciados na Main e injetados na estação através do método adicionarSensor().
A vantagem é que podemos adicionar novos tipos de sensores (ex: umidade do ar) sem precisar alterar uma única linha de código dentro da classe EstacaoMonitoramento.

## Como Executar

1. Salve os arquivos EstacaoMonitoramento.java e Main.java na mesma pasta.
2. Abra o terminal nessa pasta.
3. Compile o código com o comando:
   ```bash
   javac *.java
