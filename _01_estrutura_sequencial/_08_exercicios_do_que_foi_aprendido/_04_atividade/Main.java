package _01_estrutura_sequencial._08_exercicios_do_que_foi_aprendido._04_atividade;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        int numeroDoFuncionario;
        double horasTrabalhadas,valorPagoHora, salario;
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o número do Funcionário: ");
        numeroDoFuncionario = sc.nextInt();
        System.out.println("Digite o total de horas trabalhados por ele: ");
        horasTrabalhadas = sc.nextDouble();
        System.out.println("Digite o valor pago por hora do funcionário: ");
        valorPagoHora = sc.nextDouble();

        salario = horasTrabalhadas * valorPagoHora;
        
        System.out.println("Número do funcionário = " + numeroDoFuncionario);
        System.out.println("Salário do funcionário = " + salario);
                



        sc.close();

    }
}
