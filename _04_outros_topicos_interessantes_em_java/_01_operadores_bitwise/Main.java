package _04_outros_topicos_interessantes_em_java._01_operadores_bitwise;

public class Main {
    public static void main(String[] args) {
        
        int numero1 = 89; // 0101 1001
        int numero2 = 60; // 0011 1100

        System.out.println(Integer.toBinaryString(numero1 & numero2));
        System.out.println(Integer.toBinaryString(numero1 | numero2));
        System.out.println(Integer.toBinaryString(numero1 ^ numero2));


    }
}
