package model;

import interfaces.Arma;

public class Metralhadora implements Arma {

    @Override
    public String descricao() {
        return "Metraladora 8mm";
    }

    @Override
    public String tipoMunicao() {
        return "comum";
    }

    @Override
    public int cadenciaTiro() {
        return 600;
    }

    @Override
    public double carga() {
        return 200;
    }

    @Override
    public double danoAdistancia() {
        return 3;
    }

    @Override
    public int danoFisico() {
        return 0;
    }

    @Override
    public boolean permiteUpgrade(String tipoUpgrade) {
        return true;
    }
}
