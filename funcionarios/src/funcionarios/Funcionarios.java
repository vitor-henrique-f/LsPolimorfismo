
package funcionarios;

public class Funcionarios {

    
    public static void main(String[] args) {

        Funcionario f1 = new Gerente("Ana", 8000, "Administração");
        Funcionario f2 = new Vendedor("Carlos", 3000, "Vendas");
        Funcionario f3 = new Programador("João", 5000, "TI");
        Funcionario f4 = new Designer("Marina", 4000, "Design");
        Funcionario f5 = new SuporteTecnico("Pedro", 2500, "Suporte");

        f1.trabalhar();
        f2.trabalhar();
        f3.trabalhar();
        f4.trabalhar();
        f5.trabalhar();
        
    }
    
}
