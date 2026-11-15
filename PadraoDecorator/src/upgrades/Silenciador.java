package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class Silenciador extends UpgradeDecorator {
    public Silenciador(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("silenciador")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " silenciada";
    }
}
