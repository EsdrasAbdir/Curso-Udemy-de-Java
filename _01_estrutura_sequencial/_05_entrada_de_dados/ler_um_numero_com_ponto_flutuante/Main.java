package _01_estrutura_sequencial._05_entrada_de_dados.ler_um_numero_com_ponto_flutuante;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("\tDigite um número com ponto flutuante: ");
        
        Double x = sc.nextDouble();

        System.out.println();
        System.out.printf("\tO número digitado foi: %.2f%n ",x);


        sc.close();
    }

}
