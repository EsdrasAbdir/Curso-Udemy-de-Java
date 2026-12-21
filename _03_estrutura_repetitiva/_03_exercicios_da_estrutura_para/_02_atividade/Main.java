package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._02_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int numeroLido = 0;
        int numero = 0;
        int numeroIn = 0;
        int numeroOut = 0;

        System.out.println("----Números dentro(in) e fora(out) do intervalo [10,20]----");
        System.out.printf("\tDigite o número de números a serem lidos: ");

        numeroLido = sc.nextInt();

        System.out.println();
        for (int i = 0; i < numeroLido;i++){
            System.out.printf("\tDigite o número: ");
            numero = sc.nextInt();

            if( 10 <= numero && numero <=20 ){
                numeroIn++;
            }
            else{
                numeroOut++;
            }
            System.out.println();
        }

        System.out.printf("%d in",numeroIn);

         System.out.println();
         
        System.out.printf("%d out",numeroOut);
        sc.close();
    }
}
