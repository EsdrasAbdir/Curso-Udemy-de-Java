package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._08_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double imposto = 0.0;
        
        

        System.out.printf("\n\tDigite seu salário com ponto flutuante: \n");
        double salario = sc.nextDouble();

        if(salario <= 2000.00){
            System.out.println("Isento");
        }

        else if(salario <= 3000.00 ){
            imposto = (salario - 2000.00) * 0.08;
            System.out.printf("%.2f%n",imposto);
            
        }
        else if (salario <= 4500.00 ){
           imposto = (1000 * 0.08) + (salario - 3000.00) * 0.18;
           System.out.printf("%.2f%n",imposto);
        }

        else if (salario > 4500) {
            imposto = (1000 * 0.08) + (1500.00 * 0.18) + (salario - 4500.00) * 0.28;
            System.out.printf("%.2f%n",imposto);
            
            
        }





        sc.close();
    }
}
