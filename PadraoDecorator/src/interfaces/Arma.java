package interfaces;

public interface Arma {
    String descricao();
    String tipoMunicao();
    double carga();
    double danoAdistancia();
    int danoFisico();
    int cadenciaTiro();
    boolean permiteUpgrade(String tipoUpgrade);

}
