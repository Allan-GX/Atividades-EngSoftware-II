package composite;

import observer.ObservadorCasa;
import java.util.ArrayList;
import java.util.List;

public class Grupo implements ElementoCasa {
    private final String nome;
    private final List<ElementoCasa> filhos = new ArrayList<>();

    public Grupo(String nome) {
        this.nome = nome;
    }

    @Override
    public String nome() {
        return nome;
    }

    public List<ElementoCasa> getFilhos() {
        return filhos;
    }

    public void adicionar(ElementoCasa elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento não pode ser nulo.");
        }
        if (elemento == this || contemElemento(elemento)) {
            throw new IllegalArgumentException("Não é permitido adicionar um grupo dentro de si mesmo ou criar ciclo.");
        }
        if (!filhos.contains(elemento)) {
            filhos.add(elemento);
        }
    }

    public void remover(ElementoCasa elemento) {
        filhos.remove(elemento);
    }

    private boolean contemElemento(ElementoCasa alvo) {
        if (!(alvo instanceof Grupo)) {
            return false;
        }
        for (ElementoCasa filho : filhos) {
            if (filho == alvo) {
                return true;
            }
            if (filho instanceof Grupo && ((Grupo) filho).contemElemento(alvo)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void ligar() {
        for (ElementoCasa filho : filhos) {
            filho.ligar();
        }
    }

    @Override
    public void desligar() {
        for (ElementoCasa filho : filhos) {
            filho.desligar();
        }
    }

    @Override
    public double consumoWatts() {
        double total = 0.0;
        for (ElementoCasa filho : filhos) {
            total += filho.consumoWatts();
        }
        return total;
    }

    @Override
    public void exibir(int nivel) {
        StringBuilder indentacao = new StringBuilder();
        for (int i = 0; i < nivel; i++) {
            indentacao.append("  ");
        }
        System.out.println(indentacao.toString() + nome + " (" + formatarWatts(consumoWatts()) + " W)");
        for (ElementoCasa filho : filhos) {
            filho.exibir(nivel + 1);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o) {
        for (ElementoCasa filho : filhos) {
            filho.inscreverEmTodos(o);
        }
    }

    private String formatarWatts(double valor) {
        if (valor == Math.rint(valor)) {
            return String.valueOf((long) valor);
        }
        return String.valueOf(valor);
    }
}