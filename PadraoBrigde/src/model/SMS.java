package model;

import abstration.AppMensagem;
import interfaces.INotificacao;

public class SMS extends AppMensagem {

    public SMS(INotificacao notificacao){
        super(notificacao);
    }

    @Override
    public void verificar(Notificacao tipoNotificacao) {
        notificacao.notificar(tipoNotificacao,"Novo SMS!");
    }
}
