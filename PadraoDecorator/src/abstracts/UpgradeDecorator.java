package abstracts;

import interfaces.Arma;

public class UpgradeDecorator implements Arma {

    private final Arma arma;

    public UpgradeDecorator(Arma arma) {
        this.arma = arma;
    }

    @Override
    public String descricao() {
        return arma.descricao();
    }

    @Override
    public String tipoMunicao() {
        return arma.tipoMunicao();
    }

    @Override
    public double carga() {
        return arma.carga();
    }

    @Override
    public double danoAdistancia() {
        return arma.danoAdistancia();
    }

    @Override
    public int danoFisico() {
        return arma.danoFisico();
    }

    @Override
    public int cadenciaTiro() {
        return arma.cadenciaTiro();
    }

    @Override
    public boolean permiteUpgrade(String tipoUpgrade) {
        return arma.permiteUpgrade(tipoUpgrade);
    }
}
