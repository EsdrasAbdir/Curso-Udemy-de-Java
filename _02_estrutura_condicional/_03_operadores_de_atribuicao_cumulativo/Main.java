package _02_estrutura_condicional._03_operadores_de_atribuicao_cumulativo;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    int tempoGastoEmMinutos;
    double planoBasico = 50.00;
    double valorFinal;

    System.out.println("\tDigite o tempo usado do plano em minutos: \n");
    tempoGastoEmMinutos = sc.nextInt();
    

    if (tempoGastoEmMinutos > 100){

    valorFinal = planoBasico += (tempoGastoEmMinutos - 100) * 2.0; // += é o atribuidor acumulativo
    System.out.printf("\t O valor total = %.2f R$%n",valorFinal);
    
    }

    else {
        System.out.printf("\t O valor total é %.2f R$%n",planoBasico);
    }


    }





}