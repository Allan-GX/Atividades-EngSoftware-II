package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class MunicaoIncendiaria extends UpgradeDecorator {
    public MunicaoIncendiaria(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("munição_incendiaria")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String tipoMunicao(){
        return "incendiaria";
    }

    @Override
    public double danoAdistancia() {
        return super.danoAdistancia() + 5;
    }
}
