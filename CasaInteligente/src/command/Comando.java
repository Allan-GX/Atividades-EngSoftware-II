package command;

public interface Comando {
    void executar();
    void desfazer();
    String descricao(); // ex.: "Ligar Sala"
}