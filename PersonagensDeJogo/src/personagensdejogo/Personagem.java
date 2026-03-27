
package personagensdejogo;

public class Personagem {
    
    private String nome; 
    private int nivel;
    private int vida;
    
    public Personagem(String nome, int nivel, int vida){
      this.nome = nome;
      if (nivel > 0) {
            this.nivel = nivel;
        } else {
            System.out.println("Nível inválido");
        }
      if (vida > 0) {
            this.vida = vida;
        } else {
            System.out.println("Vida inválida");
        }
    }
    
    public void setNome(String nome){
      this.nome = nome;
    }
    
    public void setNivel(int nivel){
        if (nivel > 0) {
            this.nivel = nivel;
        } else {
            System.out.println("Nível inválido");
        }
    } 
    
    public void setVida(int vida){
        if (vida > 0) {
            this.vida = vida;
        } else {
            System.out.println("Vida inválida");
        }
    }
    
    public String getNome(){
      return nome;
    }
    
    public int getNivel(){
      return nivel;
    }
    
    public int getVida(){
      return vida;
    }
    
    public void atacar(){
        System.out.println("O personagem ataca");
    }
    
}
