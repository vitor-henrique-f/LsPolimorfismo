
package veiculos;


public class Veiculos {

   
    public static void main(String[] args) {

        Veiculo v1 = new Carro("Toyota", "Corolla", 2020);
        Veiculo v2 = new Moto("Honda", "CG 160", 2021);
        Veiculo v3 = new Bicicleta("Caloi", "Elite", 2019);
        Veiculo v4 = new Aviao("Boeing", "737", 2015);
        Veiculo v5 = new Barco("Yamaha", "FX Cruiser", 2022);
        
        v1.mover();
        v2.mover();
        v3.mover();
        v4.mover();
        v5.mover();
        
    }
    
}
