package service;

import interfaces.INotificacao;
import model.Notificacao;

public class NotificacaoUrgente implements INotificacao {

    @Override
    public void notificar(Notificacao tipoNotificacao, String mensagem) {
        tipoNotificacao.mostrarNotUrgente(mensagem);
    }
}
