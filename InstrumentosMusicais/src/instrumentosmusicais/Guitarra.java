
package instrumentosmusicais;


public class Guitarra extends Instrumento{
    
    public Guitarra(String nome, String tipo, String fabricante) {
        super(nome, tipo, fabricante);
    }

    @Override
    public void tocar() {
        System.out.println("A guitarra está sendo tocada com amplificação");
    }
    
}
