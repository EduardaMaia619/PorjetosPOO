import java.util.Scanner;

public class formas {
    public static void main(String[] args) {

        int menu = 0;
        double area = 0, base = 0, altura = 0, lado = 0, diagonalMaior = 0, diagonalMenor = 0, baseMaior = 0,
                baseMenor = 0;

        Scanner tecladoScanner = new Scanner(System.in);

        System.out.println("---------- Calculadora de area de formas geometricas--------");
        menu = tecladoScanner.nextInt();

        if (menu == 1) {
            System.out.println("calcule a area do triangulo");

            // entrada de valor da base
            System.out.println("Informe o valor da base: ");
            base = tecladoScanner.nextDouble();

            // Entrada de valor da altura
            System.out.println(" informe o valor da altura: ");
            altura = tecladoScanner.nextDouble();

            // Calculo da area vezes e retorna o valor em uma saida no terminal.
            area = base * altura / 2;
            System.out.println("o valor da area do triangulo é: " + area);

        }

        if (menu == 2) {
            System.out.println("calcule a area do quadrado");

            System.out.println("informe o valor da altura: ");
            altura = tecladoScanner.nextDouble();

            if (menu == 3) {
                System.out.println("calcule a area do trapezio");

                System.out.println("informe o valor da altura: ");
                altura = tecladoScanner.nextDouble();

                if (menu == 4) {
                    System.out.println("calcule a area do losango");
                }
            }

        }
    }

}