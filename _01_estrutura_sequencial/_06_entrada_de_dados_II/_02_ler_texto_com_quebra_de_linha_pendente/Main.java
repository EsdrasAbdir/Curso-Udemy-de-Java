package _01_estrutura_sequencial._06_entrada_de_dados_II._02_ler_texto_com_quebra_de_linha_pendente;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int x;
        String s1,s2,s3;
        System.out.printf("\tDigite um número inteiro: ");
        x = sc.nextInt(); // O enter virá ao buffer da memória.
        sc.nextLine();
        System.out.printf("\tDigite o primeiro texto: ");
        s1 = sc.nextLine();
        System.out.printf("\tDigite o segundo texto: ");
        s2 = sc.nextLine();
        System.out.printf("\tDigite o terceiro texto: ");
        s3 = sc.nextLine();


        System.out.println("\tDados digitados:");
        System.out.println(x);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);


        sc.close();



    }
}
