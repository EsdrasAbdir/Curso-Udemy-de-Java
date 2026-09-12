package _01_estrutura_sequencial._06_entrada_de_dados_II._01_ler_texto_ate_a_quebra_de_linha;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in, java.nio.charset.StandardCharsets.UTF_8);

        String s1, s2, s3;
        System.out.printf("\tDigite o primeiro texto: ");
        s1 = sc.nextLine();
        System.out.printf("\tDigite o segundo texto: ");
        s2 = sc.nextLine();
        System.out.printf("\tDigite o terceiro texto: ");
        s3 = sc.nextLine();


        System.out.printf("\tSeu primeiro texto foi '%s'\n",s1);
        System.out.printf("\tSeu segundo texto foi '%s'\n",s2);
        System.out.printf("\tSeu terceiro texto foi '%s'\n",s3);


        sc.close();



    }
}
