package _02_estrutura_condicional._01_estrutura_condicional_if_else;

public class Main {
    public static void main(String[] args) {
       
        int hora = 12;

        if (hora >= 0 && hora < 12){
            System.out.println("\tBom dia!");
        }
        else if(hora >= 12 && hora < 18){
            System.out.println("\tBoa tarde!");
        }
        else if(hora >= 18 && hora <= 23){
            System.out.println("\tBoa noite!");
        }
        else{
            System.out.println("\tHora inválida!");
        }
    }
}
