
package sonsdeanimais;


public class SonsDeAnimais {

    
    public static void main(String[] args) {

      Animal a1 = new Cachorro("Laika", 3, 6);
      Animal a2 = new Gato("Schrodinger", 6, 6);
      Animal a3 = new Vaca("Jennifer", 10, 250);
      Animal a4 = new Cavalo("James", 8, 130);
      Animal a5 = new Leao("Alex", 7, 150);
      
      a1.emitirSom();
      a2.emitirSom();
      a3.emitirSom();
      a4.emitirSom();
      a5.emitirSom();
      
    }
    
}
