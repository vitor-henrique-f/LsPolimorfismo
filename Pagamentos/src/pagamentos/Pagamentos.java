
package pagamentos;


public class Pagamentos {

    
    public static void main(String[] args) {

        Pagamento p1 = new CartaoDeCredito(150.0, "26/03/2026", "Compra online");
        Pagamento p2 = new Pix(75.0, "26/03/2026", "Pagamento rápido");
        Pagamento p3 = new Dinheiro(50.0, "26/03/2026", "Pagamento em loja");
        Pagamento p4 = new Boleto(200.0, "26/03/2026", "Conta de luz");
        Pagamento p5 = new TransferenciaBancaria(500.0, "26/03/2026", "Transferência entre contas");

        p1.processarPagamento();
        p2.processarPagamento();
        p3.processarPagamento();
        p4.processarPagamento();
        p5.processarPagamento();
        
    }
    
}
