
package formasgeometricas;


public class Trapezio extends Forma{
    
    private double baseMenor;
    private double altura;

    public Trapezio(String cor, double baseMaior, double baseMenor, double altura) {
        super(cor, "Trapézio", baseMaior);
        if (baseMenor > 0) {
          this.baseMenor = baseMenor;  
        } else {
          System.out.println("Base inválida");
        }
        if (altura > 0) {
          this.altura = altura;  
        } else {
          System.out.println("Altura inválida");
        }
    }

    public double getBaseMenor() {
        return baseMenor;
    }

    public void setBaseMenor(double baseMenor) {
        if (baseMenor > 0) {
          this.baseMenor = baseMenor;  
        } else {
          System.out.println("Base inválida");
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
        return ((getDimensaoPrincipal() + baseMenor) * altura) / 2;
    }
    
}
