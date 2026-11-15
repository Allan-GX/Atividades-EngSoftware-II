package service;

import interfaces.INotificacao;
import model.Notificacao;

public class NotificacaoSimples implements INotificacao {

    @Override
    public void notificar(Notificacao tipoNotificacao, String mensagem) {
        tipoNotificacao.mostrarNotSimples(mensagem);
    }
}
