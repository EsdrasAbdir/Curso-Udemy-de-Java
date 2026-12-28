package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._07_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N;
        double quadrado;
        double cubo;

        System.out.print("\tDigite um valor N, mostraremos =  N linhas, em sequência quadrado e cubo do valor:  ");
        N = sc.nextInt();
        System.out.println();

        for (int i = 1; i <= N; i++){
            quadrado = Math.pow(i, 2);
            cubo =  Math.pow(i,3);
            System.out.printf("\t%d\t%.0f\t%.0f",i,quadrado,cubo);
            System.out.println();
        }

        sc.close();
    }
}
