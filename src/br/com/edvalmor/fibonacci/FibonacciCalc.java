package br.com.edvalmor.fibonacci;

import java.util.HashMap;
import java.util.Map;

public class FibonacciCalc {

    private Map<Integer, Integer> memo = new HashMap<>();

    public FibonacciCalc(int n){
        System.out.println("O fibonacci da posição " + n + " é: " + fibRecursaoMemo(n));
    }

    public int fibRecursaoMemo(int n) {

        Integer valorMemoria = memo.get(n);
        if (valorMemoria != null){
            return valorMemoria;
        }

        if (n < 2)
            return n;
        int resultado = fibRecursaoMemo(n-1) + fibRecursaoMemo(n-2);
        memo.put(n, resultado);

        return resultado;
    }

    public int fibRecursao(int n) {
        if (n < 2)
            return n;
        return fibRecursao(n-1) + fibRecursao(n-2);
    }
}
