
package transporte;


public class Trem extends Trans{
    
    public Trem(String nome, String empresa, int capacidade) {
        super(nome, empresa, capacidade);
    }
    
    @Override
    public void calcularTarifa(){
       System.out.println("Tarifa do trem = 5R$");
   }
    
}
