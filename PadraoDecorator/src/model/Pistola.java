package model;

import interfaces.Arma;

public class Pistola implements Arma {

    @Override
    public String descricao() {
        return "Pistola 9mm";
    }

    @Override
    public String tipoMunicao() {
        return "comum";
    }

    @Override
    public double carga() {
        return 18;
    }

    @Override
    public double danoAdistancia() {
        return 10;
    }

    @Override
    public int danoFisico() {
        return 0;
    }

    @Override
    public int cadenciaTiro() {
        return 40;
    }

    @Override
    public boolean permiteUpgrade(String tipoUpgrade) {
        return true;
    }
}
