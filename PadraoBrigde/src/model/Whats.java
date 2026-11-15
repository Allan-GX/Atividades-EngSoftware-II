package model;

import abstration.AppMensagem;
import interfaces.INotificacao;
import service.NotificacaoCobranca;

public class Whats extends AppMensagem {

    public Whats(INotificacao notificacao){
        super(notificacao);
    }

    @Override
    public void verificar(Notificacao tipoNotificacao) {
        notificacao.notificar(tipoNotificacao,"Você recebeu uma nova mensagem!");
    }
}
