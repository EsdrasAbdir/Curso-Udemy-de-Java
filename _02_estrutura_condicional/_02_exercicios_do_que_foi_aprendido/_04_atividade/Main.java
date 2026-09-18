package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._04_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("\tDigite a hora inicial do jogo: ");
        int horaInicial = sc.nextInt();

        System.out.print("\tDigite a hora final do jogo: ");
        int horaFinal = sc.nextInt();


        int duracaoDoJogo;

        if (horaInicial < horaFinal){
            duracaoDoJogo = horaFinal - horaInicial;
        }
        else{
            duracaoDoJogo = (24 - horaInicial) + horaFinal;
           
        }
         System.out.println("\t"+ duracaoDoJogo + " horas de jogo");


        sc.close();
    }
}
