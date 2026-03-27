
package instrumentosmusicais;


public class InstrumentosMusicais {

    
    public static void main(String[] args) {

        Instrumento i1 = new Violao("Violão Clássico", "Cordas", "Yamaha");
        Instrumento i2 = new Piano("Piano de Cauda", "Teclas", "Steinway");
        Instrumento i3 = new Bateria("Bateria Acústica", "Percussão", "Pearl");
        Instrumento i4 = new Flauta("Flauta Doce", "Sopro", "Yamaha");
        Instrumento i5 = new Guitarra("Guitarra Elétrica", "Cordas", "Fender");
        
        i1.tocar();
        i2.tocar();
        i3.tocar();
        i4.tocar();
        i5.tocar();
        
    }
    
}
