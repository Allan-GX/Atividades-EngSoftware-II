package command;

import composite.ArCondicionado;

public class AjustarTemperaturaComando implements Comando {
    private final ArCondicionado ar;
    private final int novaTemperatura;
    private int temperaturaAnterior;

    public AjustarTemperaturaComando(ArCondicionado ar, int graus) {
        this.ar = ar;
        this.novaTemperatura = graus;
    }

    @Override
    public void executar() {
        temperaturaAnterior = ar.getTemperatura();
        ar.setTemperatura(novaTemperatura);
    }

    @Override
    public void desfazer() {
        ar.setTemperatura(temperaturaAnterior);
    }

    @Override
    public String descricao() {
        return "Ajustar " + ar.nome() + " para " + novaTemperatura + " °C";
    }
}