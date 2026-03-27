
package profissoes;


public class Profissao {
    
    private String nome;
    private double salarioMedio;
    private String area;

    public Profissao(String nome, double salarioMedio, String area) {
        this.nome = nome;
        this.area = area;
        if (salarioMedio > 0) {
          this.salarioMedio = salarioMedio;  
        } else {
          System.out.println("Salário inválido");
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalarioMedio() {
        return salarioMedio;
    }

    public void setSalarioMedio(double salarioMedio) {
        if (salarioMedio > 0) {
          this.salarioMedio = salarioMedio;  
        } else {
          System.out.println("Salário inválido");
        }
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public void executarTrabalho() {
        System.out.println("Executando atividades da profissão...");
    }
    
}
