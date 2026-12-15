package _02_estrutura_condicional._05_expressao_condicional_ternaria;

public class Main {
    public static void main(String[] args){


        // ( condição ) ? valor_se_verdadeiro : valor_se_falso

        double preco = 34.5;
        double desconto;

        // preco < 20 = desconto de 10%. Else = desconto de 5%

        desconto = (preco < 20 ) ? preco * 0.1 : preco * 0.05; 

        System.out.println("O desconto  = " + desconto);
    }
}
