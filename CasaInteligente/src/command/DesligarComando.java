package command;

import composite.Dispositivo;
import composite.ElementoCasa;
import composite.Grupo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DesligarComando implements Comando {
    private final ElementoCasa alvo;
    private final Map<Dispositivo, Boolean> estadosAnteriores = new LinkedHashMap<>();

    public DesligarComando(ElementoCasa alvo) {
        this.alvo = alvo;
    }

    @Override
    public void executar() {
        estadosAnteriores.clear();
        for (Dispositivo d : coletarDispositivos(alvo)) {
            estadosAnteriores.put(d, d.isLigado());
        }
        alvo.desligar();
    }

    @Override
    public void desfazer() {
        for (Map.Entry<Dispositivo, Boolean> entry : estadosAnteriores.entrySet()) {
            Dispositivo d = entry.getKey();
            boolean estavaLigado = entry.getValue();
            if (estavaLigado) {
                d.ligar();
            } else {
                d.desligar();
            }
        }
    }

    @Override
    public String descricao() {
        return "Desligar " + alvo.nome();
    }

    private List<Dispositivo> coletarDispositivos(ElementoCasa elemento) {
        List<Dispositivo> resultado = new ArrayList<>();
        if (elemento instanceof Dispositivo) {
            resultado.add((Dispositivo) elemento);
        } else if (elemento instanceof Grupo) {
            for (ElementoCasa filho : ((Grupo) elemento).getFilhos()) {
                resultado.addAll(coletarDispositivos(filho));
            }
        }
        return resultado;
    }
}