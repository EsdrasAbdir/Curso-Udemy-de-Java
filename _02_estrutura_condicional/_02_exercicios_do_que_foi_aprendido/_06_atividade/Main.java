package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._06_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um valor: ");
        double valor = sc.nextDouble();

        if(valor >= 0 && valor <= 25) {
            System.out.println("\t"+ valor + " está no intervalo(0,25)");
        }
        else if(valor > 25 && valor <= 50){
            System.out.println("\t"+ valor + " está no intervalo(25,50)");
        }
        else if(valor > 50 && valor <= 75){
            System.out.println("\t"+ valor + " está no intervalo(50,75)");
        }
        else if(valor > 75 && valor <= 100){
            System.out.println("\t"+ valor + " está no intervalo(75,100)");
        }
        else {
            System.out.println("\tFora do intervalo");
        }

        sc.close();
    }
}
