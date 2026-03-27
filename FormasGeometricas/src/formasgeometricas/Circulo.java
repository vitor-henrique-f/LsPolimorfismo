
package formasgeometricas;


public class Circulo extends Forma{
    
    public Circulo(String cor, double raio) {
        super(cor, "Círculo", raio);
    }

    @Override
    public double calcularArea() {
        double raio = getDimensaoPrincipal();
        return Math.PI * raio * raio;
    }
    
}
