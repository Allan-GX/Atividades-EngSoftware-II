package model;

public class Notificacao {
    public void mostrarNotSimples(String mensagem){
        System.out.println("pop-up: " + mensagem);
    }
    public void mostrarNotUrgente(String mensagem){
        System.out.println("URGENTE : " + mensagem);
    }
    public void mostrarNotCobranca(String mensagem){
        System.out.println("Lembrete de pagamento: " + mensagem);
    }
}
