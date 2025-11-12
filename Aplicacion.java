import clases.Algoritmos;

public class Aplicacion {
   public static void main(String[] args) {
        
        boolean resultadoEsPar1 = Algoritmos.esPar(4);
        System.out.println("-1--Resultado Es Par: " + resultadoEsPar1);

        boolean resultadoEsPar2 = Algoritmos.esPar(5);
        System.out.println("-1--Resultado Es Par: " + resultadoEsPar2);

        boolean resultadoEsPrimo1 = Algoritmos.esPrimo(11);
        System.out.println("-2--Resultado Es Primo: " + resultadoEsPrimo1);

        boolean resultadoEsPrimo2 = Algoritmos.esPrimo(9);
        System.out.println("-2--Resultado Es Primo: " + resultadoEsPrimo2);
   
        String resultadoStringEnReversa1 = Algoritmos.stringEnReversa("Alondra Vasquez");
        System.out.println("-3--Resultado String En Reversa: " + resultadoStringEnReversa1);

        boolean reultadoEsPalindromo1 = Algoritmos.esPalindromo("Reconocer");
        System.out.println("-4--Resultado Es Palindromo: " + reultadoEsPalindromo1);

        boolean reultadoEsPalindromo2 = Algoritmos.esPalindromo("Lagrima");
        System.out.println("-4--Resultado Es Palindromo: " + reultadoEsPalindromo2);

        System.out.println("-5--Reusltado Secuencia FizzBuzz: ");
        Algoritmos.secuenciaFizzBuzz(15);
    }
}
