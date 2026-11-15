import interfaces.Arma;
import model.Bazuca;
import model.Metralhadora;
import model.Pistola;
import upgrades.*;

public class Main {
    public static void main(String[] args) {

        Arma pistola = new Pistola();
        Arma metralha = new Metralhadora();
        Arma bazuca = new Bazuca();

        pistola = new CanoLongo(pistola);
        pistola = new Silenciador(pistola);
        pistola = new Baioneta(pistola);
        pistola = new MiraLaser(pistola);
        pistola = new PenteEstendido(pistola);
        pistola = new RecargaRapida(pistola);
        pistola = new MunicaoExplosiva(pistola);

        metralha = new MunicaoRicochete(metralha);
        metralha = new PenteEstendido(metralha);

        System.out.println(pistola.descricao());
        System.out.println(pistola.danoAdistancia());
        System.out.println(pistola.danoFisico());
        System.out.println(pistola.tipoMunicao());

        System.out.println(metralha.carga());
        System.out.printf("%.2f%n",metralha.danoAdistancia());

        bazuca = new Silenciador(bazuca);
        System.out.println(bazuca.descricao());

    }
}