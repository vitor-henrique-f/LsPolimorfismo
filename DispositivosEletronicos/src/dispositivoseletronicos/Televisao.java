
package dispositivoseletronicos;

public class Televisao extends Dispositivo{
    
    public Televisao(String marca, String modelo, int consumoEnergia) {
        super(marca, modelo, consumoEnergia);
    }
    
    @Override
    public void ligar(){
    System.out.println("Você ligou a televisão");
  }
    
}
