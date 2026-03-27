
package dispositivoseletronicos;


public class DispositivosEletronicos {

    public static void main(String[] args) {

      Dispositivo d1 = new Televisao("LG", "OLED evo", 100);
      Dispositivo d2 = new Computador("Apple", "Macbook", 60);
      Dispositivo d3 = new Smartphone("Iphone", "15", 50);
      Dispositivo d4 = new Tablet("Apple", "Ipad 11a" , 55);
      Dispositivo d5 = new Smartwatch("Apple", "Series 11", 30);
        
      d1.ligar();
      d2.ligar();
      d3.ligar();
      d4.ligar();
      d5.ligar();
      
    }
    
}
