package _01_estrutura_sequencial._08_exercicios_do_que_foi_aprendido._01_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int num_1;
        int num_2;
        int soma;

        System.out.printf("\tDigite o primeiro número inteiro: ");
        num_1 = sc.nextInt();
        System.out.printf("\tDigite o segundo número inteiro: ");
        num_2 = sc.nextInt();
        soma = num_1 + num_2;
        System.out.println(num_1 +" + "+ num_2 + " = " + soma);

        sc.close();



        
    }
}
