public class Main {
    public static void main(String[] args) {
        
        Forma[] formas = new Forma[3];

        formas[0] = new Circulo(8.0);    
        formas[1] = new Quadrado(5.0);   
        formas[2] = new Retangulo(9.0, 6.0); 

        
        for (Forma forma : formas) {
            System.out.println("Área: " + forma.calcularArea());
        }
    }
}