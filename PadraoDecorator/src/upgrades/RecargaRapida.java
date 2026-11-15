package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class RecargaRapida extends UpgradeDecorator {
    public RecargaRapida(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("recarga_rapida")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " com Recarga rapida";
    }
}
