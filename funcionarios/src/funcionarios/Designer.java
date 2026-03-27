
package funcionarios;


public class Designer extends Funcionario{
    
    public Designer(String nome, double salario, String setor) {
        super(nome, salario, setor);
    }

    @Override
    public void trabalhar() {
        System.out.println("O designer está criando interfaces e layouts");
    }
    
}
