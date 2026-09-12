package _01_estrutura_sequencial._03_concatenar_varios_elementos;
import java.util.Locale;
public class Main {
    public static void main(String[] args){
    Locale.setDefault(Locale.US);
    String nome = "Maria";
    int idade = 31;
    double renda = 4000.000;

    System.out.printf("%s tem  %d anos e ganha %.2f reais",nome,idade,renda);
    }
}
