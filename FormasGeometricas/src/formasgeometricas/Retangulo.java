
package formasgeometricas;


public class Retangulo extends Forma{
    
    private double altura;

    public Retangulo(String cor, double base, double altura) {
        super(cor, "Retângulo", base);
        if (altura > 0) {
          this.altura = altura;  
        } else {
          System.out.println("Altura inválida");
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura > 0) {
          this.altura = altura;  
        } else {
          System.out.println("Altura inválida");
        }
    }

    @Override
    public double calcularArea() {
        return getDimensaoPrincipal() * altura;
    }
    
}
