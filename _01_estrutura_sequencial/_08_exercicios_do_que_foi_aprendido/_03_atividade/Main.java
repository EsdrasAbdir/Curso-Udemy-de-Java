package _01_estrutura_sequencial._08_exercicios_do_que_foi_aprendido._03_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int A, B, C, D, diferencaDoProduto;

        System.out.println("Digite o valor A: ");
        A = sc.nextInt();
        
        System.out.println("Digite o valor B: ");
        B = sc.nextInt();

        
        System.out.println("Digite o valor C: ");
        C = sc.nextInt();

        System.out.println("Digite o valor D: ");
        D = sc.nextInt();

        diferencaDoProduto = (A*B) - (C*D);
        System.out.printf("(%d * %d) - (%d * %d) = %d",A,B,C,D,diferencaDoProduto);
        sc.close();

    }
}
