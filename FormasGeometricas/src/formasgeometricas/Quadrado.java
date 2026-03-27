
package formasgeometricas;


public class Quadrado extends Forma{
    
    public Quadrado(String cor, double lado) {
        super(cor, "Quadrado", lado);
    }

    @Override
    public double calcularArea() {
        double lado = getDimensaoPrincipal();
        return lado * lado;
    }
    
}
