
package dispositivoseletronicos;


public class Tablet extends Dispositivo{
    
    public Tablet(String marca, String modelo, int consumoEnergia) {
        super(marca, modelo, consumoEnergia);
    }
    
    @Override
    public void ligar(){
    System.out.println("Você ligou o tablet");
  }
    
}
