package service;

import interfaces.INotificacao;
import model.Notificacao;

public class NotificacaoCobranca implements INotificacao {

    @Override
    public void notificar(Notificacao tipoNotificacao, String mensagem) {
        tipoNotificacao.mostrarNotCobranca(mensagem);
    }
}
