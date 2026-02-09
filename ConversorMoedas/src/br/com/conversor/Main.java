package br.com.conversor;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 7) {

            System.out.println("\n=== CONVERSOR DE MOEDAS ===");
            System.out.println("1 - USD -> BRL");
            System.out.println("2 - BRL -> USD");
            System.out.println("3 - ARS -> BRL");
            System.out.println("4 - BOB -> BRL");
            System.out.println("5 - CLP -> BRL");
            System.out.println("6 - COP -> BRL");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 6) {
                System.out.print("Digite o valor: ");
                double valor = scanner.nextDouble();

                double resultado = 0;

                switch (opcao) {
                    case 1 -> resultado = ConversorMoeda.converter("USD", "BRL", valor);
                    case 2 -> resultado = ConversorMoeda.converter("BRL", "USD", valor);
                    case 3 -> resultado = ConversorMoeda.converter("ARS", "BRL", valor);
                    case 4 -> resultado = ConversorMoeda.converter("BOB", "BRL", valor);
                    case 5 -> resultado = ConversorMoeda.converter("CLP", "BRL", valor);
                    case 6 -> resultado = ConversorMoeda.converter("COP", "BRL", valor);
                }

                System.out.println("Valor convertido: " + resultado);
            }
        }

        scanner.close();
        System.out.println("Programa encerrado.");
    }
}
