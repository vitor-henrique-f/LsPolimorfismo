
package dispositivoseletronicos;

public class Smartwatch extends Dispositivo{
    
    public Smartwatch(String marca, String modelo, int consumoEnergia) {
        super(marca, modelo, consumoEnergia);
    }
    
    @Override
    public void ligar(){
    System.out.println("Você ligou o smartwatch");
  }
    
}
