package exercicio2;

import java.util.Scanner;

public class imc {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("""
                    Bem vindo a Calculadora IMC
                    Indice de Massa Corporal
                    Como funciona? Simples!
                    divide o seu peso (em kg) pela sua altura (em metros) ao quadrado (altura x altura)
                    usando a fórmula: IMC = Peso / (Altura x Altura)
                """);

        System.out.println("\n digite seu peso (apenas os numeros inteiros Ex:70)");

        int peso = leitor.nextInt();

        System.out.println("\n Seu peso = " + peso);
        System.out.println("\n digite sua altura (ex: 1,70) ");

        double altura = leitor.nextDouble();

        System.out.println("\n Sua altura = " + altura);

        double calculo = (altura * altura);
        double calculoImc = peso / calculo;

        System.out.println("\n esse e seu IMC " + calculoImc);
        System.out.println("\n vamos o comparar com a tabela de classificação de adultos ");

        if (calculoImc < 18.5) {
            System.out.println("Magreza");
        } else if (calculoImc >= 18.5 && calculoImc < 24.9) {
            System.out.println("normal");
        } else if (calculoImc >= 25 && calculoImc < 29.9) {
            System.out.println("sobre peso");
        } else if (calculoImc >= 30 && calculoImc < 39.9) {
            System.err.println("obesidade");
        } else {
            System.out.println("obesidade grave");
        }

        leitor.close();

    }

}
