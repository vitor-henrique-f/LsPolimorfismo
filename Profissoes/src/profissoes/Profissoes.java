
package profissoes;


public class Profissoes {

    
    public static void main(String[] args) {

        Profissao p1 = new Medico("Médico", 15000);
        Profissao p2 = new Professor("Professor", 5000);
        Profissao p3 = new Engenheiro("Engenheiro", 10000);
        Profissao p4 = new Advogado("Advogado", 12000);
        Profissao p5 = new Arquiteto("Arquiteto", 9000);
        
        p1.executarTrabalho();
        p2.executarTrabalho();
        p3.executarTrabalho();
        p4.executarTrabalho();
        p5.executarTrabalho();
        
    }
    
}
