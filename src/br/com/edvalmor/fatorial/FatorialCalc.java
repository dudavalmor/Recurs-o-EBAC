package br.com.edvalmor.fatorial;

public class FatorialCalc {

    public FatorialCalc(int n) {
        int resultado = fatorialRecursao(n);
        System.out.println("O fatorial de " + n + " é: " + resultado);
    }


    private int fatorialRecursao(int n){

        if ( n <= 1 )
            return 1;
        return n * fatorialRecursao(n-1);
    }
}
