package _03_estrutura_repetitiva._03_exercicios_da_estrutura_para._04_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int numeroPares;
        double numerador;
        double denominador;
        double resultado;

        System.out.print("\tDigite um número de pares a serem divididos: ");
        numeroPares = sc.nextInt();
        System.out.println();


        for(int i = 0; i < numeroPares;i++){
            System.out.print("\tDigite o numerador: ");
            numerador = sc.nextDouble();
            System.out.print("\tDigite o denominador: ");
            denominador = sc.nextDouble();
            System.out.println();

            if(denominador == 0){
                System.out.println("\tDivisão impossível");
            }

            else{
                resultado = numerador / denominador;
                System.out.println("\tResultado = " + resultado);
            }

        }
        


        sc.close();

    }
}
