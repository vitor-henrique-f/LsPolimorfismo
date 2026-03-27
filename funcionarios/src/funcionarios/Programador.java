
package funcionarios;


public class Programador extends Funcionario{
   
    public Programador(String nome, double salario, String setor) {
        super(nome, salario, setor);
    }

    @Override
    public void trabalhar() {
        System.out.println("O programador está escrevendo código");
    }
    
}
