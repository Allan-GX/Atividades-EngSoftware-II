package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class MunicaoRicochete extends UpgradeDecorator {
    public MunicaoRicochete(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("munição_ricochete")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String tipoMunicao(){
        return "ricochete";
    }

    @Override
    public double danoAdistancia() {
        return super.danoAdistancia() * 0.80;
    }
}
