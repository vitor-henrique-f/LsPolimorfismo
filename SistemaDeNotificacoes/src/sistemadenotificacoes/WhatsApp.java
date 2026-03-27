
package sistemadenotificacoes;


public class WhatsApp extends Notificacao{

    public WhatsApp(String destinatario, String mensagem, String dataEnvio) {
        super(destinatario, mensagem, dataEnvio);
    }
    
    @Override
    public void enviar() {
        System.out.println("Enviando WHATSAPP para " + getDestinatario());
        System.out.println("Mensagem: " + getMensagem());
    }
    
}
