package br.com.edvalmor.numerofislands;

import java.util.Scanner;

public class NumeroOfIslandsChallenger {

    public NumeroOfIslandsChallenger(){
        int [][] mapa = montaMapa();
        System.out.println("\n\n");
        exibe(mapa);
        System.out.println();

        int numIlhas = 0;

        for (int i = 0; i < mapa.length; i++){
            for (int j = 0; j < mapa[0].length; j++){

               //encontrou uma ilha
                if(mapa[i][j] == 1){
                    numIlhas++;
                    zerarVizinhos(mapa, i, j);
                }
            }
        }
        System.out.println("Existem " + numIlhas + " neste mapa");
    }

    private void zerarVizinhos(int[][] mapa, int i, int j) {

        if(j >= mapa[0].length || j < 0 || i < 0 || i >= mapa.length || mapa[i][j] == 0)
            return;

        mapa[i][j] = 0;
        zerarVizinhos(mapa, i, j + 1); //direita
        zerarVizinhos(mapa, i, j-1); //esquerda
        zerarVizinhos(mapa, i + 1, j); //baixo
        zerarVizinhos(mapa, i -1, j); //cima
        zerarVizinhos(mapa, i + 1, j - 1);//diagonal esquerda
        zerarVizinhos(mapa, i + 1, j + 1);//diagonal direita
    }

    private void exibe(int[][] mapa) {
        for (int i = 0; i < mapa.length; i++){
            for (int j = 0; j < mapa[0].length; j++){
                System.out.print(mapa[i][j] + " ");
            }

            System.out.println();
        }
    }

    private int[][] montaMapa() {
        System.out.println("Bem-vindo ao cálculo de ilhas do seu mapa. Monte sua ilha digitando 1 para terra firma e 0 para mar. \n");

        Scanner leia = new Scanner(System.in);

        System.out.println("Primeiro, digite a quantidade de elementos para as colunas: ");
        int i = leia.nextInt();

        System.out.println("Agora, digite a quantidade de elementos para as linhas: ");
        int j = leia.nextInt();
        
        int[][] mapaDeLinhas = new int[i][j];
        for(int x = 0; x < mapaDeLinhas.length; x++){
            for(int y = 0; y <mapaDeLinhas[0].length; y++){
                System.out.println("Digite o elemento [" + x + "][" + y + "]: ");
                
                int localTerraOuMar = -1;
                while (localTerraOuMar < 0 || localTerraOuMar > 1){
                    localTerraOuMar = leia.nextInt();
                    
                    menssagemEntradaValida(localTerraOuMar, x, y);
                }
                mapaDeLinhas[x][y] = localTerraOuMar;
            }
        }
        
        return mapaDeLinhas;
    }

    private void menssagemEntradaValida(int entrada, int x, int y) {
        if(isEntradaValida(entrada))
            System.out.println("Você digitou uma entrada inválida. Digite 0 ou 1 para o " +
                    "elemento [" + x + "][" + y + "]: ");
    }

    private boolean isEntradaValida(int entrada) {
        return entrada < -1 || entrada > 1;
    }
}
