package _01_estrutura_sequencial._04_casting_exemplo;

public class Main {
    public static void main(String[] args){

        int a, b;
        double resultado;

        a = 5;
        b = 2;

        resultado = (double) a/b; //casting para double, pois o compilador entende que o resultado de operação aritmética de dois inteiros é sempre um número inteiro.

        System.out.println(resultado);

    }
}
