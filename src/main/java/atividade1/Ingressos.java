package atividade1;

import java.util.Scanner;

// Author: André Vinícius Barros Macambira
public class Ingressos {

    public static void main(String[] args) {
        int priceClassA = 50;
        int priceClassB = 30;
        int priceClassC = 20;
        int numTicketsSoldA, numTicketsSoldB, numTicketsSoldC;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de ingressos vendidos da classe A: ");
        numTicketsSoldA = scanner.nextInt();
        System.out.print("Digite o número de ingressos vendidos da classe B: ");
        numTicketsSoldB = scanner.nextInt();
        System.out.print("Digite o número de ingressos vendidos da classe C: ");
        numTicketsSoldC = scanner.nextInt();

        double totalAmountA = numTicketsSoldA * priceClassA;
        double totalAmountB = numTicketsSoldB * priceClassB;
        double totalAmountC = numTicketsSoldC * priceClassC;

        System.out.println("A quantidade de ingressos vendidos da classe A foi: " + numTicketsSoldA +
                ". E o total arrecado foi de: " + totalAmountA + "$");

        System.out.println("A quantidade de ingressos vendidos da classe B foi: " + numTicketsSoldB +
                ". E o total arrecado foi de: " + totalAmountB + "$");

        System.out.println("A quantidade de ingressos vendidos da classe C foi: " + numTicketsSoldC +
                ". E o total arrecado foi de: " + totalAmountC + "$");

        System.out.printf("O total vendido foi de: %d e o total arrecadado foi de: %.2f$"
                , (numTicketsSoldA + numTicketsSoldB + numTicketsSoldC)
                , (totalAmountA + totalAmountB + totalAmountC)
        );
        scanner.close();
    }
}