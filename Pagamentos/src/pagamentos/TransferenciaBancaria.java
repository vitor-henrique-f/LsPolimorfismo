
package pagamentos;


public class TransferenciaBancaria extends Pagamento{
    
    public TransferenciaBancaria(double valor, String data, String descricao) {
        super(valor, data, descricao);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento realizado por transferência bancária");
    }
    
}
