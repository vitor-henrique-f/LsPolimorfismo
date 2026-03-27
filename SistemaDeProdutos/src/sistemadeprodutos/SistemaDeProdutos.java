
package sistemadeprodutos;

public class SistemaDeProdutos {

   
    public static void main(String[] args) {

        Produto p1 = new Livro("Java Básico", 100);
        Produto p2 = new Eletronico("Celular", 2000);
        Produto p3 = new Roupa("Camiseta", 80);
        Produto p4 = new Alimento("Arroz", 30);
        Produto p5 = new Movel("Mesa", 500);

        System.out.println(p1.calcularPrecoFinal());    
        System.out.println(p2.calcularPrecoFinal());    
        System.out.println(p3.calcularPrecoFinal());    
        System.out.println(p4.calcularPrecoFinal());    
        System.out.println(p5.calcularPrecoFinal());   
     
    }
}