package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class MiraMecanica extends UpgradeDecorator {
    public MiraMecanica(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("mira_mecanica")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " com mira Mecanica";
    }
}
