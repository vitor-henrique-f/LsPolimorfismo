
package instrumentosmusicais;


public class Piano extends Instrumento{
    
    public Piano(String nome, String tipo, String fabricante) {
        super(nome, tipo, fabricante);
    }

    @Override
    public void tocar() {
        System.out.println("O piano está sendo tocado");
    }
    
}
