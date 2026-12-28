package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._06_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in); 
        
        int numero;

        System.out.print("\tDigite um número e veja seus divisores: ");
        numero = sc.nextInt();
        System.out.println();
        System.out.println("====Lista de divisores====");
        
        for (int i = 1; i <= numero; i++){
            if( numero % i == 0) {
                System.out.println("\t" + i);
            }

        }



        sc.close();
    }
}
