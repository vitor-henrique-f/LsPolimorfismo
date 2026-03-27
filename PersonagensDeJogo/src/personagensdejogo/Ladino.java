
package personagensdejogo;

public class Ladino extends Personagem{
    
    public Ladino(String nome, int nivel, int vida) {
        super(nome, nivel, vida);
    }
    
    @Override
    public void atacar(){
        System.out.println("O ladino perfura o alvo");
    }
    
}
