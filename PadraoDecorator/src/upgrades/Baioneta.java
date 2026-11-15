package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class Baioneta extends UpgradeDecorator {
    public Baioneta(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("baioneta")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " com baioneta acoplada";
    }

    @Override
    public int danoFisico() {
        return super.danoFisico() + 30;
    }
}
