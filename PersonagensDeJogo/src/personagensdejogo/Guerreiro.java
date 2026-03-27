
package personagensdejogo;


public class Guerreiro extends Personagem{
    
    public Guerreiro(String nome, int nivel, int vida) {
        super(nome, nivel, vida);
    }
    
    @Override
    public void atacar(){
        System.out.println("O guerreiro fatia o alvo");
    }
    
}
