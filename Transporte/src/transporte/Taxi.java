
package transporte;

public class Taxi extends Trans{
    
    public Taxi(String nome, String empresa, int capacidade) {
        super(nome, empresa, capacidade);
    }
    
    @Override
    public void calcularTarifa(){
       System.out.println("Tarifa do taxi = 5R$ + 2,50R$ por quilômetro");
   }
    
}
 