package _01_estrutura_sequencial._05_entrada_de_dados.ler_varios_tipos_de_dados;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        String x;
        int y;
        double z;

        System.out.print("\nDigite uma palavra: ");
        x = sc.next();
        System.out.print("\nDigite um número inteiro: ");
        y = sc.nextInt();
        System.out.print("\nDigite um número com ponto flutuante: ");
        z = sc.nextDouble();

        System.out.println("\tDados digitados:");
        System.out.println(x);
        System.out.println(y);
        System.out.printf("%.2f%n",z);

        sc.close();

    }
}
