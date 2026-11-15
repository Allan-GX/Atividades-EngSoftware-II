package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class MiraTelescopica extends UpgradeDecorator {
    public MiraTelescopica(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("mira_telescópica")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " com mira Telescópica";
    }
}
