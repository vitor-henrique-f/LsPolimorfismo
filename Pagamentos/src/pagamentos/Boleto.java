
package pagamentos;


public class Boleto extends Pagamento{
    
    public Boleto(double valor, String data, String descricao) {
        super(valor, data, descricao);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado via boleto bancário");
    }
    
}
