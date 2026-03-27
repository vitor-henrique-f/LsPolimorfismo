
package instrumentosmusicais;

public class Flauta extends Instrumento{
    
     public Flauta(String nome, String tipo, String fabricante) {
        super(nome, tipo, fabricante);
    }

    @Override
    public void tocar() {
        System.out.println("A flauta está sendo soprada");
    }
    
}
