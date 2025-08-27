package Ejercicio1;

import java.util.ArrayList;

public class EjercicioUno {
    public static void main(String[] args) {

        ArrayList<Integer> numeros = new ArrayList<>();
        for(int i=0; i <= 10; i++) {
            numeros.add(i);
        }

        int sumaPares = 0, sumaImpares = 0;
        for(int n : numeros) {
            if (n % 2 == 0) {
                sumaPares += n;
            }else {
                sumaImpares += n;
            }
        }
        System.out.println("Suma de pares: " + sumaPares);
        System.out.println("Suma de impars: " + sumaImpares);

        System.out.println("Números primos en la lista:");
        for (int n : numeros){
            if (esPrimo(n)){
                System.out.println(n + " ");
            }
        }
        System.out.println();
    }

    public static boolean esPrimo(int n){
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++){
            if (n % i == 0) return false;
        }
        return true;
    }
}
