package exercicio1;

import java.util.Scanner;

public class termometro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a temperatura em celcius para ser convertida para fahrenheit ");

        int celcius = scanner.nextInt();
        double multiplicador = 1.8;
        double calculo = (celcius * multiplicador) + 32;

        System.out.println("convertido celcius para fahrenheit: " + calculo);

        System.out.println("digite a temperatura em fahrenheit para ser convertida em celcius");
        
        double fahrenheit = scanner.nextDouble();
        double conversorFah = (fahrenheit - 32) * 5 / 9;

        System.out.println("Convertido fahrenheit para celcius: " + conversorFah);

        scanner.close();
    }

}
