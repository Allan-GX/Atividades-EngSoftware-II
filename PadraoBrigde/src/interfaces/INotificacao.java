package interfaces;
import model.Notificacao;

public interface INotificacao {
    void notificar(Notificacao tipoNotificacao, String mensagem);
}
