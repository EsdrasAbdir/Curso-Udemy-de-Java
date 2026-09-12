package _01_estrutura_sequencial._02_escrevendo_e_formatando_tipo_double;
import java.util.Locale;
public class Main {
    public static void main(String[] args){

        double valor = 10.35784;
        Locale.setDefault(Locale.US);
        System.out.println(valor);
        
        System.out.printf("%.2f%n",valor);
        System.out.printf("%.4f%n",valor);
        System.out.printf("%.6f%n",valor);
       
    }
}
