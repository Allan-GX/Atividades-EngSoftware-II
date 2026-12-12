package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class ControleRemoto {
    private final Comando[] botoes = new Comando[6];
    private final Deque<Comando> pilhaDesfazer = new ArrayDeque<>();
    private final Deque<Comando> pilhaRefazer = new ArrayDeque<>();

    public void definirBotao(int numero, Comando comando) {
        if (numero < 0 || numero >= botoes.length) {
            throw new IllegalArgumentException("Botão inválido: " + numero + ". Use de 0 a 5.");
        }
        botoes[numero] = comando;
    }

    public void pressionar(int numero) {
        if (numero < 0 || numero >= botoes.length) {
            System.out.println("Aviso: botão inválido (" + numero + ").");
            return;
        }
        Comando comando = botoes[numero];
        if (comando == null) {
            System.out.println("Aviso: botão " + numero + " não configurado.");
            return;
        }
        comando.executar();
        pilhaDesfazer.push(comando);
        pilhaRefazer.clear();
    }

    public void desfazer() {
        if (pilhaDesfazer.isEmpty()) {
            System.out.println("Aviso: não há nada para desfazer.");
            return;
        }
        Comando comando = pilhaDesfazer.pop();
        comando.desfazer();
        pilhaRefazer.push(comando);
    }

    public void refazer() {
        if (pilhaRefazer.isEmpty()) {
            System.out.println("Aviso: não há nada para refazer.");
            return;
        }
        Comando comando = pilhaRefazer.pop();
        comando.executar();
        pilhaDesfazer.push(comando);
    }
}