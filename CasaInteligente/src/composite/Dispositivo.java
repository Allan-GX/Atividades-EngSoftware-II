package composite;

import observer.ObservadorCasa;
import java.util.ArrayList;
import java.util.List;

public abstract class Dispositivo implements ElementoCasa {
    private final String nome;
    private final double potenciaWatts;
    private boolean ligado;
    private final List<ObservadorCasa> observadores = new ArrayList<>();

    protected Dispositivo(String nome, double potenciaWatts) {
        this.nome = nome;
        this.potenciaWatts = potenciaWatts;
        this.ligado = false;
    }

    @Override
    public String nome() {
        return nome;
    }

    public double potenciaWatts() {
        return potenciaWatts;
    }

    public boolean isLigado() {
        return ligado;
    }

    @Override
    public void ligar() {
        if (!ligado) {
            ligado = true;
            notificarObservadores();
        }
    }

    @Override
    public void desligar() {
        if (ligado) {
            ligado = false;
            notificarObservadores();
        }
    }

    @Override
    public double consumoWatts() {
        return ligado ? potenciaWatts : 0.0;
    }

    @Override
    public void exibir(int nivel) {
        StringBuilder indentacao = new StringBuilder();
        for (int i = 0; i < nivel; i++) {
            indentacao.append("  ");
        }
        String estado = ligado ? "ligado" : "desligado";
        System.out.println(indentacao.toString() + nome + " [" + estado + "]");
    }

    public void inscrever(ObservadorCasa o) {
        if (o != null && !observadores.contains(o)) {
            observadores.add(o);
        }
    }

    public void cancelar(ObservadorCasa o) {
        observadores.remove(o);
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o) {
        inscrever(o);
    }

    protected void notificarObservadores() {
        for (ObservadorCasa o : new ArrayList<>(observadores)) {
            o.dispositivoMudou(this);
        }
    }
}