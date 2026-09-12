package _01_estrutura_sequencial._05_entrada_de_dados.ler_uma_palavra;

import java.util.Scanner;

public class Main{

public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    
    String x;
    
    System.out.println("Digite uma palavra: ");
    x = sc.next();
    
    System.out.println("Você digitou: " + x);

    sc.close();
    

}
}