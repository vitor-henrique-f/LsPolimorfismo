
package sistemadenotificacoes;

public class SMS extends Notificacao{

    public SMS(String destinatario, String mensagem, String dataEnvio) {
        super(destinatario, mensagem, dataEnvio);
    }
    
    @Override
    public void enviar() {
        System.out.println("Enviando SMS para " + getDestinatario());
        System.out.println("Mensagem: " + getMensagem());
    }
    
}
