package abstration;

import model.Notificacao;
import interfaces.INotificacao;

public abstract class AppMensagem {

    protected INotificacao notificacao;

    public AppMensagem(INotificacao notificacao){
        this.notificacao = notificacao;
    }

    public void proximaNotificacao(INotificacao novaNotificacao){
        this.notificacao = novaNotificacao;
    }

    public abstract void verificar(Notificacao tipoNotificacao);
}
