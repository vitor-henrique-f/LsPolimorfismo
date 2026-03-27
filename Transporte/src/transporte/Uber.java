
package transporte;


public class Uber extends Trans{
    
    public Uber(String nome, String empresa, int capacidade) {
        super(nome, empresa, capacidade);
    }
    
    @Override
    public void calcularTarifa(){
       System.out.println("Tarifa do uber = 1,60R$ por quilômetro");
   }
    
}
