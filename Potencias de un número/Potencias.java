public class Potencias {

     public static int potencia_Numero(int base, int exponente) {
        if (exponente == 0) {
            return 1;
            
        } else {
            int resultado1 = potencia_Numero (base, exponente - 1); 
            return base * resultado1;
        }
    }

    public static void main(String[] args) {
        int a = 5;  
        int b = 4;  
        int resultado = potencia_Numero(a, b);

        System.out.println("El resultado es: " + resultado);
  
    }
}