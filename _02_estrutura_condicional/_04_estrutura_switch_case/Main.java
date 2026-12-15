package _02_estrutura_condicional._04_estrutura_switch_case;

import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        int numero;
        String dia;

        System.out.printf("\t Digite um número e será dado o dia da semana: ");
        numero = sc.nextInt();

        switch (numero) {
            case 1:
                dia = "Domingo";
                break;
            case 2: 
                dia = "Segunda-feira";
                break;
            case 3:
                dia = "Terça-feira";
                break;
            case 4:
                dia = "Quarta-feira";
                break;
            case 5:
                dia = "Quinta-feira";
                break;
            case 6: 
                dia = "Sexta-feira";
                break;
            case 7:
                dia = "Sábado";
                break;
            default:
                dia = "valor inválido";
                break;
        }

        System.out.println("Dia da semana: " + dia);
    }

}
