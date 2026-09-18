package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._01_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("\tDigite um número inteiro: ");
        
        int x = sc.nextInt();

        if (x < 0){
            System.out.printf("\tO número %d é negativo",x);
        }
        else {
            System.out.printf("\tO número %d é positivo",x);
        }

        sc.close();
    }
}
