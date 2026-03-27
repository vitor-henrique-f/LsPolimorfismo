
package personagensdejogo;

public class Arqueiro extends Personagem{
    
    public Arqueiro(String nome, int nivel, int vida) {
        super(nome, nivel, vida);
    }
    
    @Override
    public void atacar(){
        System.out.println("O arqueiro dispara contra o alvo");
    }
    
}
