
package transporte;


public class Transporte {

    
    public static void main(String[] args) {

      Trans t1 = new Onibus("São josé", "Esteio mob", 50);
      Trans t2 = new Metro("8-Diamante", "ViaMobilidade", 200);
      Trans t3 = new Trem("Trem do corcovado", "Rio de janeiro", 300);
      Trans t4 = new Uber("Marcelo", "Uber", 4);
      Trans t5 = new Taxi("Jurema", "Coopertax", 4);
      
      t1.calcularTarifa();
      t2.calcularTarifa();
      t3.calcularTarifa();
      t4.calcularTarifa();
      t5.calcularTarifa();
      
    }
    
}
