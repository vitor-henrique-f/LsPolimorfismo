
package dispositivoseletronicos;


public class Dispositivo {
    
  private String marca;
  private String modelo;
  private int consumoEnergia;
  
  public Dispositivo(String marca, String modelo, int consumoEnergia){
    this.marca = marca;
    this.modelo = modelo;
    if (consumoEnergia >= 0) {
          this.consumoEnergia = consumoEnergia;
      } else {
          System.out.println("Consumo inválido");
      }
  }
  
  public void setMarca(String marca){
    this.marca = marca;  
  }
  
  public void setModelo(String modelo){
    this.modelo = modelo;
  }
  
  public void setConsumoEnergia(int consumoEnergia){
      if (consumoEnergia >= 0) {
          this.consumoEnergia = consumoEnergia;
      } else {
          System.out.println("Consumo inválido");
      }
  }
  
  public String getMarca(){
    return marca;
  }
  
  public String getModelo(){
    return modelo;
  }
  
  public int getConsumoEnergia(){
    return consumoEnergia;
  }
  
  public void ligar(){
    System.out.println("Você ligou o dispositivo");
  }
  
}
