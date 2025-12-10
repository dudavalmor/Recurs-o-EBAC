package br.com.edvalmor.exercicio;

public class Ex1Calc {

    public Ex1Calc(int n){
        int saida = escadasRecursao(n);
        System.out.println("Podemos subir as escadas de " + saida + " maneiras.");

    }

    private int escadasRecursao(int n) {

        if (n <= 3)
            return n;
        return escadasRecursao(n-1) + escadasRecursao(n-2);


    }
}
