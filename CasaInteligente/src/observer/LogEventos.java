package observer;

import composite.Dispositivo;
import java.util.ArrayList;
import java.util.List;

public class LogEventos implements ObservadorCasa {
    private final List<String> eventos = new ArrayList<>();

    @Override
    public void dispositivoMudou(Dispositivo d) {
        String estado = d.isLigado() ? "ligado" : "desligado";
        eventos.add(d.nome() + ": " + estado);
    }

    public void imprimir() {
        for (String evento : eventos) {
            System.out.println(evento);
        }
    }
}