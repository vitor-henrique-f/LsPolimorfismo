
package transporte;

public class Onibus extends Trans{
    
    public Onibus(String nome, String empresa, int capacidade) {
        super(nome, empresa, capacidade);
    }
    
    @Override
    public void calcularTarifa(){
       System.out.println("Tarifa do onibus = 4R$");
   }
    
}
