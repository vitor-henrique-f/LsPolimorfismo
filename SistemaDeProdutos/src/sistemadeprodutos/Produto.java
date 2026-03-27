
package sistemadeprodutos;


public class Produto {
    
    private String nome;
    private double preco;
    private String categoria;

    public Produto(String nome, double preco, String categoria) {
        this.nome = nome;
        this.categoria = categoria;
        if (preco > 0) {
          this.preco = preco;            
        } else {
            System.out.println("Preço inválido");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
          this.preco = preco;            
        } else {
            System.out.println("Preço inválido");
        }
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double calcularPrecoFinal() {
        return preco;
    }
    
}
