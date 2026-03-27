
package sistemadenotificacoes;


public class Telegram extends Notificacao{

    public Telegram(String destinatario, String mensagem, String dataEnvio) {
        super(destinatario, mensagem, dataEnvio);
    }
    
    @Override
    public void enviar() {
        System.out.println("Enviando TELEGRAM para " + getDestinatario());
        System.out.println("Mensagem: " + getMensagem());
    }
    
}
