
package instrumentosmusicais;


public class Violao extends Instrumento{
    
    
    public Violao(String nome, String tipo, String fabricante) {
        super(nome, tipo, fabricante);
    }

    @Override
    public void tocar() {
        System.out.println("O violão está sendo dedilhado");
    }
    
}
