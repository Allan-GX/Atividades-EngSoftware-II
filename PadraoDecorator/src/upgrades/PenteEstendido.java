package upgrades;

import abstracts.UpgradeDecorator;
import interfaces.Arma;

public class PenteEstendido extends UpgradeDecorator {
    public PenteEstendido(Arma arma) {
        super(arma);
        if (!arma.permiteUpgrade("pente_estendido")) {
            throw new UnsupportedOperationException("Este tipo de arma não suporta esse upgrade!");
        }
    }

    @Override
    public String descricao(){
        return super.descricao() + " com pente estendido";
    }

    @Override
    public double carga() {
        return super.carga() / 0.50;
    }
}
