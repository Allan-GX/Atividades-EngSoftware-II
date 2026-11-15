package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class MunicaoPerfurante extends UpgradeDecorator {
    public MunicaoPerfurante(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("munição_perfurante")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String tipoMunicao(){
        return "perfurante";
    }

    @Override
    public double danoAdistancia() {
        return super.danoAdistancia() + 2;
    }
}
