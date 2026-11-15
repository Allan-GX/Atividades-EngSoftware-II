import abstration.AppMensagem;
import model.Notificacao;
import model.SMS;
import model.Whats;
import service.NotificacaoCobranca;
import service.NotificacaoSimples;
import service.NotificacaoUrgente;

public class Main {
    public static void main(String[] args) {
        Notificacao notificacao = new Notificacao();

        Whats whats = new Whats(new NotificacaoSimples());
        SMS sms = new SMS(new NotificacaoCobranca());

        whats.verificar(notificacao);

        whats.proximaNotificacao(new NotificacaoCobranca());
        whats.verificar(notificacao);

        whats.proximaNotificacao(new NotificacaoUrgente());
        whats.verificar(notificacao);

        sms.verificar(notificacao);
    }
}