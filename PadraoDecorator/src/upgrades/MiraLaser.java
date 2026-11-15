package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class MiraLaser extends UpgradeDecorator {
    public MiraLaser(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("mira_laser")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " com mira a Laser";
    }
}
