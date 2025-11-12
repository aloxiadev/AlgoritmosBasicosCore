package clases;

public class Algoritmos {
    //Se crea método estatico boolean con parametro entero
    public static boolean esPar(int par){
        //Se evalúa se el numero ingresado es par
        return par % 2 == 0;
    }

    //Se crea método estatico boolean con parametro entero
    public static boolean esPrimo(int primo){
        //Se evalúa si numero ingresado es primo o no
        if(primo <= 1){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(primo); i++){
            if(primo % i == 0){
                return false;
            }
        }
        return true;
    }

    //Se crea método estatico String con parametro string
    public static String stringEnReversa(String reversa){
        //Se crea una variable que tome la palabra invertida
        String palabra = "";
        //Se crea ciclo para recorrer la palabra desde la ultima letra hacia el inicio
        for(int i = reversa.length() - 1; i >= 0; i--){
            palabra += reversa.charAt(i);
        }
        return palabra;
    }

    //Se crea método estatico boolean con parametro string
    public static boolean esPalindromo(String palindromo){
        //Se tranforma palabra a minusculas
        palindromo = palindromo.toLowerCase();
        //Se llama al método stringEnReversa para guardar resultado en variable
        String palabra = stringEnReversa(palindromo);
        //Se evalúa si son iguales. 
        return palindromo.equals(palabra);
    }

    //Se crea método estatico void con parametro entero
    public static void secuenciaFizzBuzz(int numero){
        //Se crea ciclo que recorra desde el 1 hasta el numero ingresado
        for(int i = 1; i <= numero; i++){
            //Se crea if que evalúa los divisibles
            if(i % 3 == 0 && i % 5 == 0){
                System.out.println("FizzBuzz");
            }else if(i % 3 == 0){
                System.out.println("Fizz");
            }else if(i % 5 == 0){
                System.out.println("Buzz");
            }else{
                System.out.println(i + " ");
            }
        }
    }
}
