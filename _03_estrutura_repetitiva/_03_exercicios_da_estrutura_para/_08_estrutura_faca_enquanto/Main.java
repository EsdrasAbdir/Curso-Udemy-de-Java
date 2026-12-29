package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._08_estrutura_faca_enquanto;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String letra = null;
        double celsius;
        double fahrenheit;

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        
        do{
        System.out.print("\tDigite valor em Celsius para converter para fahrenheit: ");
        celsius = sc.nextDouble();
        fahrenheit = (9 * celsius)/5 + 32;
        
        System.out.println();
        System.out.printf("\tEquivalente em Fahrenheit: %.1f",fahrenheit);
        System.out.println();
        System.out.print("\tDeseja repetir (s/n)?: ");
        letra = sc.next();
        

        } while (letra.equalsIgnoreCase("s"));



        sc.close();
    }
}
