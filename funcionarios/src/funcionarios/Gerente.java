
package funcionarios;


public class Gerente extends Funcionario{
    
    public Gerente(String nome, double salario, String setor) {
        super(nome, salario, setor);
    }

    @Override
    public void trabalhar() {
        System.out.println("O gerente está gerenciando a equipe");
    }
    
}
