package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._02_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("\tDigite um número inteiro: ");

        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.printf("\tO número %d é par.",num);
        }
        else {
            System.out.printf("\tO número %d é ímpar",num);
        }


        sc.close();
    }
}
