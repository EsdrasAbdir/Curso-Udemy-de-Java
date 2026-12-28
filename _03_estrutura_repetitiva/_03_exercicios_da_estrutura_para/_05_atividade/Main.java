package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._05_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numero;
        int acumulador = 1;
        int contador;

        System.out.print("\tDigite o valor do número e verá seu fatorial: ");
        numero = sc.nextInt();
        System.out.println();

        for (contador = numero; contador >= 1; contador--){
            acumulador *= contador;
        }

        System.out.println("\t" + acumulador);


        sc.close();
    }
}
