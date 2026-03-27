
package sistemadenotificacoes;


public class Push extends Notificacao{
    
    public Push(String destinatario, String mensagem, String dataEnvio) {
        super(destinatario, mensagem, dataEnvio);
    }
    
    @Override
    public void enviar() {
        System.out.println("Enviando PUSH para " + getDestinatario());
        System.out.println("Mensagem: " + getMensagem());
    }
    
}
