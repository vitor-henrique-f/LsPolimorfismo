
package profissoes;


public class Engenheiro extends Profissao{
    
    public Engenheiro(String nome, double salarioMedio) {
        super(nome, salarioMedio, "Engenharia");
    }

    @Override
    public void executarTrabalho() {
        System.out.println("Projetando e desenvolvendo soluções técnicas.");
    }
    
}
