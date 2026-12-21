package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._03_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    Locale.setDefault(Locale.US);

    int N;
    double a;
    double b;
    double c;
    double somaDosPesos = 10.0;
    double mediaPonderada = 0.0;

    Scanner sc = new Scanner(System.in);
    System.out.println("Média ponderada, 'a' peso 2, 'b' peso 3  e 'c' peso 5");
    System.out.println();
    System.out.print("\tDigite o número de casos de teste: ");
    
    N = sc.nextInt();

    System.out.println();

    for(int i = 0; i < N; i++){
    
    System.out.print("\tDigite o valor de 'a': ");

    a = sc.nextDouble();

    System.out.println();

    System.out.print("\tDigite o valor de 'b': ");

    b = sc.nextDouble();

    System.out.println();

    System.out.print("\tDigite o valor de 'c': ");

    c = sc.nextDouble();

    mediaPonderada = ((a * 2) + (b * 3) + (c*5))/somaDosPesos;

    System.out.println();
    System.out.printf("\tA media ponderada é %.1f%n%n",mediaPonderada);


    }




    sc.close();
    }
}
