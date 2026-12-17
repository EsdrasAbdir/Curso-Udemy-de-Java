package _03_estrutura_repetitiva._01_estrutura_enquanto;

import java.util.Scanner;

public class Main{

    public static void main(String[] args){

    Scanner sc = new Scanner(System.in);
    
    int numero;
   
    System.out.println("\tDigite um valor que será somado com o próximo. '0' para parar ");
    numero = sc.nextInt();
    int soma = 0;
    System.out.println("\t=========== Digite '0' para interromper o programa.===========\n");
    while (numero != 0) {
    
    soma += numero;
    

    System.out.println("\tDigite o próximo " + "valor: " );
    numero = sc.nextInt();

    }

    System.out.println("\tA soma dos números deu " + soma);

    sc.close();
    }

}

