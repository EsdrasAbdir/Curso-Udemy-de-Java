package _01_estrutura_sequencial._08_exercicios_do_que_foi_aprendido._05_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int codigoPrimeiraPeca, numerosPrimeiraPeca;
        double valorPrimeiraPeca;

        int codigoSegundaPeca, numerosSegundaPeca;
        double valorSegundaPeca;

        double valorTotalDasDuasPecas;

        System.out.print("\tDigite o código da primeira peça: ");
        codigoPrimeiraPeca = sc.nextInt();
        System.out.print("\tDigite o numeros de itens da primeira peça: ");
        numerosPrimeiraPeca = sc.nextInt();
        System.out.print("\tDigite o valor unitário da primeira peça: ");
        valorPrimeiraPeca = sc.nextDouble();

        System.out.print("\tDigite o código da segunda peça: ");
        codigoSegundaPeca = sc.nextInt();
        System.out.print("\tDigite o numeros de itens da segunda peça: ");
        numerosSegundaPeca = sc.nextInt();
        System.out.print("\tDigite o valor unitário da segunda peça: ");
        valorSegundaPeca = sc.nextDouble();

        valorTotalDasDuasPecas = (numerosPrimeiraPeca * valorPrimeiraPeca) + (numerosSegundaPeca * valorSegundaPeca);
        System.out.println("\t========================================================");
        System.out.printf("\tO item de código %d = %.2f R$\n",codigoPrimeiraPeca,valorPrimeiraPeca);
        System.out.printf("\tO item de código %d = %.2f R$\n",codigoSegundaPeca,valorSegundaPeca);
        System.out.printf("\t%.2f * %d itens = %.2f R$\n",valorPrimeiraPeca,numerosPrimeiraPeca,(numerosPrimeiraPeca*valorPrimeiraPeca));
        System.out.printf("\t%.2f * %d itens = %.2f R$\n",valorSegundaPeca,numerosSegundaPeca,(numerosSegundaPeca*valorSegundaPeca));
        System.out.println("\t========================================================");
        System.out.printf("\tTotal a pagar: %.2f R$\n",valorTotalDasDuasPecas);

        sc.close();

    }
}
