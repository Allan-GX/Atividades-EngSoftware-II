package composite;

import observer.ObservadorCasa;

public interface ElementoCasa {
    String nome();
    void ligar();
    void desligar();
    double consumoWatts(); // soma do que está ligado
    void exibir(int nivel); // imprime a árvore com recuo
    void inscreverEmTodos(ObservadorCasa o);
}