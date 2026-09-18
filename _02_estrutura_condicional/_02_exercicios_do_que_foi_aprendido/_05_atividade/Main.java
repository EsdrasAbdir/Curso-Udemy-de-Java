package _02_estrutura_condicional._02_exercicios_do_que_foi_aprendido._05_atividade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("\tDigite o código do produto: ");
        int codigoProduto = sc.nextInt();


        System.out.print("\tDigite a quantidade do produto: ");
        int QuantidadeProduto = sc.nextInt();

        double precoTotal;

        if(codigoProduto == 1){
        precoTotal = 4.00 * QuantidadeProduto;
            System.out.printf("\tPreço total: %.2f R$",precoTotal);
        }
        else if(codigoProduto == 2) {
            precoTotal = 4.50 * QuantidadeProduto;
            System.out.printf("\tPreço total: %.2f R$",precoTotal);
        }
        else if(codigoProduto == 3) {
            precoTotal = 5.00 * QuantidadeProduto;
           System.out.printf("\tPreço total: %.2f R$",precoTotal);
        }
        else if(codigoProduto == 4) {
            precoTotal = 2.00 * QuantidadeProduto;
            System.out.printf("\tPreço total: %.2f R$",precoTotal);
        }
        else if(codigoProduto == 5) {
            precoTotal = 1.50 * QuantidadeProduto;
            System.out.printf("\tPreço total: %.2f R$",precoTotal);
        }
        else{
            System.out.println("\tCódigo inválido");
        }

        sc.close();
    }
}
