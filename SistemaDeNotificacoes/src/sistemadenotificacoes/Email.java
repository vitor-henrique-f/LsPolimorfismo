
package sistemadenotificacoes;


public class Email extends Notificacao{
    
    public Email(String destinatario, String mensagem, String dataEnvio) {
        super(destinatario, mensagem, dataEnvio);
    }
    
    @Override
    public void enviar() {
        System.out.println("Enviando EMAIL para " + getDestinatario());
        System.out.println("Mensagem: " + getMensagem());
    }
    
}
