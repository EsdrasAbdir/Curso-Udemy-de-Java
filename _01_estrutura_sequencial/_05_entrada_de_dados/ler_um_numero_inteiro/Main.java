package _01_estrutura_sequencial._05_entrada_de_dados.ler_um_numero_inteiro;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("\tDigite um número inteiro: " );
    int x;
    x = sc.nextInt();
    System.out.println();
    System.out.println("\tO número inteiro digitado foi: " + x);

    sc.close();
    }
}
