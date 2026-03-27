
package instrumentosmusicais;

public class Bateria extends Instrumento{
    
     public Bateria(String nome, String tipo, String fabricante) {
        super(nome, tipo, fabricante);
    }

    @Override
    public void tocar() {
        System.out.println("A bateria está sendo percutida");
    }
    
}
