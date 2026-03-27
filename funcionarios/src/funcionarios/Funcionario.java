
package funcionarios;


public class Funcionario {
    
    private String nome;
    private double salario;
    private String setor;

    public Funcionario(String nome, double salario, String setor) {
        this.nome = nome;
        this.setor = setor;
        if (salario > 0) {
          this.salario =  salario;            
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

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario > 0) {
          this.salario =  salario;            
        } else {
          System.out.println("Salário inválido");
        }
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public void trabalhar() {
        System.out.println("O funcionário está trabalhando");
    }
    
}
