package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class CanoLongo extends UpgradeDecorator {
    public CanoLongo(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("cano_longo")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " de cano longo";
    }
}
