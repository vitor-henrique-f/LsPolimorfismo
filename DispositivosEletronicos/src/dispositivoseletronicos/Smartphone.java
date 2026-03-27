
package dispositivoseletronicos;


public class Smartphone extends Dispositivo{
    
    public Smartphone(String marca, String modelo, int consumoEnergia) {
        super(marca, modelo, consumoEnergia);
    }
    
    @Override
    public void ligar(){
    System.out.println("Você ligou o smartphone");
  }
    
}
