package model;

import abstration.AppMensagem;
import interfaces.INotificacao;

public class Email extends AppMensagem {

    public Email(INotificacao notificacao){
        super(notificacao);
    }

    @Override
    public void verificar(Notificacao tipoNotificacao) {
        notificacao.notificar(tipoNotificacao,"você recebeu um novo email!");

    }
}
