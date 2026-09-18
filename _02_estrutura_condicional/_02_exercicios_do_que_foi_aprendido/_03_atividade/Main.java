package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._03_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("\tDigite um número inteiro: ");
        int A = sc.nextInt();

        System.out.print("\tDigite outro número inteiro: ");
        int B = sc.nextInt();

        if(A % B == 0 || B % A == 0) {
            System.out.printf("\tOs números %d e %d são múltiplos",A,B);
        }
        else{
             System.out.printf("\tOs números %d e %d não são múltiplos",A,B);
        }



        sc.close();
    }
}
