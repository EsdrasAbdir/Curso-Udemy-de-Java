package _01_estrutura_sequencial._08_exercicios_do_que_foi_aprendido._06_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double A, B, C;
        double π = 3.14159;

        System.out.print("\tDigite o valor de A: ");
        A = sc.nextDouble();
        System.out.print("\tDigite o valor de B: ");
        B = sc.nextDouble();
        System.out.print("\tDigite o valor de C: ");
        C = sc.nextDouble();

        double areaTriangulo = (A * C)/2;
        double areaCirculo =  π * Math.pow(C,2);
        double areaTrapezio =(A+B)*C/2;
        double areaQuadrado = Math.pow(B, 2);
        double areaRetangulo = A * B;
        
        System.out.println("\t=========================================");
        System.out.println("\tValor de A = " + A);
        System.out.println("\tValor de B = " + B);
        System.out.println("\tValor de C = " + C);
        System.out.println("\t=========================================");
        System.out.printf("\tÁrea do triângulo que tem A por base e C por altura: %.2f\n", areaTriangulo);
        System.out.printf("\tÁrea do Círculo de raio C = %.2f\n",areaCirculo);
        System.out.printf("\tÁrea do trapézio que tem A e B por bases e C por altura = %.2f\n",areaTrapezio);
        System.out.printf("\tÁrea do quadrado que tem lado B = %.2f\n",areaQuadrado);
        System.out.printf("\tÁrea do retângulo que tem lados A e B = %.2f\n",areaRetangulo);
        System.out.println("\t=========================================");
        sc.close();
    }
}
