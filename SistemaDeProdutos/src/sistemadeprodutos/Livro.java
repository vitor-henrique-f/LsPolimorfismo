
package sistemadeprodutos;

public class Livro extends Produto{
    
     public Livro(String nome, double preco) {
        super(nome, preco, "Livro");
    }

    @Override
    public double calcularPrecoFinal() {
        // 10% de desconto
        return getPreco() * 0.9;
    }
    
}
