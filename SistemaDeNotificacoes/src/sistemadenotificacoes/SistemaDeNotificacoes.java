
package sistemadenotificacoes;

public class SistemaDeNotificacoes {

    public static void main(String[] args) {

      Notificacao n1 = new Email("João", "Você foi contratado!", "10/05/1990");
      Notificacao n2 = new SMS("Maria", "Quer sair?", "10/07/1995");
      Notificacao n3 = new Push("Jorginho", "Uga Buga", "25/03/900");
      Notificacao n4 = new WhatsApp("Iza", "Eai, tudo bem?", "03/12/2020");
      Notificacao n5 = new Telegram("Marcio", "Compareça ao banco amanhã", "17/10/1993");
      
      n1.enviar();
        System.out.println("");
      n2.enviar();
        System.out.println("");
      n3.enviar();
        System.out.println("");
      n4.enviar();
        System.out.println("");
      n5.enviar();
      
    }
    
}
