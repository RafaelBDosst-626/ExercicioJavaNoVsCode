package exercicio5;

import java.util.Scanner;

public class validadorDeDados {
    public static void main(String[] args) {
        System.out.println(
                "Criar um Validador de Dados - Criar método que verifica se número é par ou ímpar, Criar método que verifica se número é positivo, negativo ou zero, Criar método que verifica se ano é bissexto");

        Scanner leitorDados = new Scanner(System.in);

        int loop = 0;

        do {
            System.out.println("""
                     1- Par ou impar
                     2- Positivo, negativo ou zero
                     3- Ano bisexto
                     4- encerrar
                    """);
            int escolha = leitorDados.nextInt();

            switch (escolha) {
                case 1:
                    System.out.println("Digite um numero");
                    int numero = leitorDados.nextInt();

                    if (numero % 2 == 0) {
                        System.out.println("e par");
                    } else {
                        System.out.println("e impar");
                    }

                    break;

                case 2:
                    System.out.println("Escolha um numero  e vou analizar se e, positivo, negativo ou 0");
                    numero = leitorDados.nextInt();

                    if (numero < 0) {
                        System.out.println("E negativo");
                    } else if (numero >= 1) {
                        System.out.println("e positivo");
                    } else {
                        System.out.println("e 0");
                    }

                    break;

                case 3:
                    System.out.println("Vamos saber se esse ano foi bisexto");
                    int ano = leitorDados.nextInt();
                    if (ano % 400 == 0) {
                        System.out.println("É ano bissexto (divisível por 400)");
                    } else if (ano % 100 == 0) {
                        System.out.println("Não é bissexto (divisível por 100 mas não por 400)");
                    } else if (ano % 4 == 0) {
                        System.out.println("É ano bissexto (divisível por 4)");
                    } else {
                        System.out.println("Não é bissexto");
                    }

                case 4:
                    System.out.println("encerrar");
                    loop = 4;
                    break;
            }

        } while (loop != 4);

        leitorDados.close();
    }
}
