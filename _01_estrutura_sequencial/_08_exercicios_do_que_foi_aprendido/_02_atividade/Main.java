package _01_estrutura_sequencial._08_exercicios_do_que_foi_aprendido._02_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double raio;
        double area;
        double π = 3.14159;

        System.out.println("Digite o raio de um círculo : ");
        raio = sc.nextDouble();

        area = π * Math.pow(raio,2);

        System.out.printf("A area do círculo é  %.4f",area);
        sc.close();




    }
}
