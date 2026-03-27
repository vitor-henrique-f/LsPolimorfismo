
package personagensdejogo;


public class Paladino extends Personagem{
    
    public Paladino(String nome, int nivel, int vida) {
        super(nome, nivel, vida);
    }
    
    @Override
    public void atacar(){
        System.out.println("O paladino esmaga o alvo");
    }
    
}
