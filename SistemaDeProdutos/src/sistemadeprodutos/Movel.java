
package sistemadeprodutos;


public class Movel extends Produto{
    
    public Movel(String nome, double preco) {
        super(nome, preco, "Móvel");
    }

    @Override
    public double calcularPrecoFinal() {
        // 10% de taxa de entrega
        return getPreco() * 1.10;
    }
    
}
