
package personagensdejogo;


public class PersonagensDeJogo {

    public static void main(String[] args) {

      Personagem p1 = new Guerreiro("Berserk", 100, 50000);
      Personagem p2 = new Mago("Frieren", 200, 30000);
      Personagem p3 = new Arqueiro("Legolas", 150, 100000);
      Personagem p4 = new Ladino("Garret", 90, 1000);
      Personagem p5 = new Paladino("Lancelot", 100, 50000);
      
      p1.atacar();
      p2.atacar();
      p3.atacar();
      p4.atacar();
      p5.atacar();
      
    }
    
}
