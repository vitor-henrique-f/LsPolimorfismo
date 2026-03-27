
package formasgeometricas;


public class Triangulo extends Forma{
    
    private double altura;
    
    public Triangulo(String cor, double base, double altura) {
        super(cor, "Triângulo", base);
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
        return (getDimensaoPrincipal() * altura) / 2;
    }
    
}
