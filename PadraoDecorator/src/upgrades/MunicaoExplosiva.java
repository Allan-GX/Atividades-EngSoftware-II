package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class MunicaoExplosiva extends UpgradeDecorator {
    public MunicaoExplosiva(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("munição_explosiva")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String tipoMunicao(){
        return "explosiva";
    }

    @Override
    public double danoAdistancia() {
        return super.danoAdistancia() + 10;
    }
}
