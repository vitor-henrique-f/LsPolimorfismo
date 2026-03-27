
package profissoes;


public class Medico extends Profissao{
    
     public Medico(String nome, double salarioMedio) {
        super(nome, salarioMedio, "Saúde");
    }

    @Override
    public void executarTrabalho() {
        System.out.println("Atendendo pacientes e realizando diagnósticos.");
    }
    
}
