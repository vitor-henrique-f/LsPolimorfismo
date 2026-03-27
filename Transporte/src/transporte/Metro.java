
package transporte;


public class Metro extends Trans{
    
    public Metro(String nome, String empresa, int capacidade) {
        super(nome, empresa, capacidade);
    }
    
    @Override
    public void calcularTarifa(){
       System.out.println("Tarifa do metro = 6R$");
   }
    
}
