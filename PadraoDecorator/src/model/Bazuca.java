package model;

import interfaces.Arma;
import java.util.Set;

public class Bazuca implements Arma {

    private final Set<String> upgradesPermitidos = Set.of("baioneta", "mira_laser", "mira_mecanica", "mira_telescópica", "recarga_rapida");

    @Override
    public String descricao() {
        return "Bazuca";
    }

    @Override
    public String tipoMunicao() {
        return "Explosiva";
    }

    @Override
    public double carga() {
        return 1;
    }

    @Override
    public double danoAdistancia() {
        return 100;
    }

    @Override
    public int danoFisico() {
        return 0;
    }

    @Override
    public int cadenciaTiro() {
        return 3;
    }

    @Override
    public boolean permiteUpgrade(String tipoUpgrade) {
        return upgradesPermitidos.contains(tipoUpgrade);
    }
}
