
package sistemadeprodutos;


public class Eletronico extends Produto{
    
    public Eletronico(String nome, double preco) {
        super(nome, preco, "Eletrônico");
    }

    @Override
    public double calcularPrecoFinal() {
        // 15% de imposto
        return getPreco() * 1.15;
    }
    
}
