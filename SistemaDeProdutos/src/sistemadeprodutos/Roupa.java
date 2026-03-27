
package sistemadeprodutos;


public class Roupa extends Produto{
    
    public Roupa(String nome, double preco) {
        super(nome, preco, "Roupa");
    }

    @Override
    public double calcularPrecoFinal() {
        // 5% de desconto
        return getPreco() * 0.95;
    }
    
}
