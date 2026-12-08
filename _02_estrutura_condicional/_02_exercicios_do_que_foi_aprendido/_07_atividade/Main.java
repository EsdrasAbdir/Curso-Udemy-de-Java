package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._07_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
        
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite um número para o eixo x com ponto flutuante: ");
    double x = sc.nextDouble();

    System.out.println("Digite um número para o eixo y com ponto flutuante: ");
    double y = sc.nextDouble();

    if (x == 0 && y == 0){
        System.out.printf("\n\tx = %.2f e y = %.2f -> Origem\n",x,y);
    }

    else if (x == 0 && y != 0){
        System.out.println("Eixo Y");
    }

    else if (x != 0 && y == 0){
        System.out.println("Eixo x");
    }

    else if (x > 0 && y > 0) {
        System.out.println("Primeiro quadrante");
    }

    else if (x < 0 && y > 0){
        System.out.println("Segundo quadrante");
    }

    else if (x < 0 && y < 0){
        System.out.println("Terceiro quadrante");
    }

    else if (x > 0 && y < 0){
        System.out.println("Quarto quadrante");
    }



    sc.close();
    }
}
