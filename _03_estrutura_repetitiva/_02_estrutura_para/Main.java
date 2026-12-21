package _03_estrutura_repetitiva._02_estrutura_para;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        int N;
        int soma = 0;
        int numero = 0;
        System.out.printf("\tDigite o número de números a serem lidos e somados: ");

        N = sc.nextInt();

        System.out.println("\n");

        for(int i = 0; i < N; i++){
        System.out.printf("\tDigite os números a serem somados: ");
        
        numero = sc.nextInt();

        System.out.println("\n");

        soma += numero;


        }
        System.out.println("Soma = " + soma);


        sc.close();
    }




}
