
package funcionarios;


public class SuporteTecnico extends Funcionario{
    
     public SuporteTecnico(String nome, double salario, String setor) {
        super(nome, salario, setor);
    }

    @Override
    public void trabalhar() {
        System.out.println("O suporte técnico está resolvendo problemas dos usuários");
    }
    
}
