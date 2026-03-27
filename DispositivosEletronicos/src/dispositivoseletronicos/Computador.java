
package dispositivoseletronicos;


public class Computador extends Dispositivo{
    
    public Computador(String marca, String modelo, int consumoEnergia) {
        super(marca, modelo, consumoEnergia);
    }
    
    @Override
    public void ligar(){
    System.out.println("Você ligou o computador");
  }
    
}
