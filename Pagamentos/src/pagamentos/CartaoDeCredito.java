
package pagamentos;

public class CartaoDeCredito extends Pagamento{
    
    public CartaoDeCredito(double valor, String data, String descricao) {
        super(valor, data, descricao);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado com cartão de crédito");
    }
    
}
