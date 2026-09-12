package _01_estrutura_sequencial._05_entrada_de_dados.ler_um_caracter;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("\tDigite um caracter: "); 
        char x = sc.next().charAt(0);

        System.out.println();
        System.out.println("\tO caracter digitado foi: " + x);

        sc.close();
    }
}
