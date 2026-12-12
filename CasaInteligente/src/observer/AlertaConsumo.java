package observer;

import composite.Dispositivo;
import composite.ElementoCasa;

public class AlertaConsumo implements ObservadorCasa {
    private final ElementoCasa casa;
    private final double limiteWatts;
    private boolean acimaDoLimite;

    public AlertaConsumo(ElementoCasa casa, double limiteWatts) {
        this.casa = casa;
        this.limiteWatts = limiteWatts;
        this.acimaDoLimite = casa.consumoWatts() > limiteWatts;
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {
        double consumoAtual = casa.consumoWatts();
        boolean agoraAcima = consumoAtual > limiteWatts;
        if (agoraAcima && !acimaDoLimite) {
            System.out.println("Se atenta viu! o consumo ultrapassou o limite de " + formatarWatts(limiteWatts) + " W (" + formatarWatts(consumoAtual) + " W)");
        }
        acimaDoLimite = agoraAcima;
    }

    private String formatarWatts(double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf((long) valor);
        }
        return String.valueOf(valor);
    }
}