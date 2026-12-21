package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._01_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

    Scanner sc = new Scanner(System.in);
    
    int numero; 

    System.out.printf("\t-----Os números ímpares de 1 até X-----\n");

    System.out.printf("\tDigite um número entre 1 a 1000: ");
    
    numero = sc.nextInt();

    if(1<= numero && numero <=1000){
        for(int i = 1; i <= numero; i++){
            if (i % 2 != 0){
                System.out.println(i);
            }
        }

    }
    



    


    sc.close();
    }
}
