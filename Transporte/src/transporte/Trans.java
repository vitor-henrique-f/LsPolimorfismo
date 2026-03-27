
package transporte;

public class Trans {
    
   private String nome;
   private int capacidade;
   private String empresa;
   
   public Trans(String nome, String empresa, int capacidade){
     this.nome = nome;
     this.empresa = empresa;
     if (capacidade > 0) {
           this.capacidade = capacidade;
       } else {
           System.out.println("Capacidade inválida");
       }
   }
   
   public void setNome(String nome){
     this.nome = nome;
   }
   
   public void setCapacidade(int capacidade){
       if (capacidade > 0) {
           this.capacidade = capacidade;
       } else {
           System.out.println("Capacidade inválida");
       }
   }
   
   public void setEmpresa(String empresa){
     this.empresa = empresa;
   }
   
   public String getNome(){
     return nome;
   }
   
   public String getEmpresa(){
     return empresa;
   }
   
   public int getCapacidade(){
     return capacidade;
   }
   
   public void calcularTarifa(){
       System.out.println("Calculando tarifa...");
   }
     
}
