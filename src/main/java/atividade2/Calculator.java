package atividade2;

import java.util.Scanner;

// Author: André Vinícius Barros Macambira
public class Calculator {
		
	public static void main(String[] args) {
        int x = 10;
        int y = 5;
        int opcoes;
        Scanner scanner = new Scanner(System.in);

        int[] nums = {1, 2, 3, 4};

        do{
            System.out.println("Digite 1 para fazer uma soma:");
            System.out.println("Digite 2 para fazer uma subtração:");
            System.out.println("Digite 3 para fazer uma multiplicação:");
            System.out.println("Digite 4 para fazer uma divisão:");
            System.out.println("Digite 0 para encerrar o programa:");
            opcoes = scanner.nextInt();

            switch (opcoes){
                case 1:
                    System.out.println(add(x, y));
                    break;
                case 2:
                    System.out.println(subtract(x, y));
                    break;
                case 3:
                    System.out.println(multiply(nums));
                    break;
                case 4:
                    System.out.println(divide(x, y));
                    break;
                default:
                    break;
            }

        } while (opcoes != 0);{
            System.out.println("Programa finalizado");
        }
        scanner.close();
    }

	private static int add(int x, int y) {
		int sum = x + y;
		return sum;
	}

	private static int subtract(int x, int y) {
		int diff = 0;
		if (x > y) {
			diff = x - y;
		} else {
			diff = y - x;
		}

		return diff;
	}

	private static int multiply(int[] numbers) {
		int temp = 1;

		for (int i = 0; i < numbers.length; i++) {
			temp = temp * numbers[i];
		}
		return temp;
	}

	private static int divide(int x, int y) {
		int divValue = 0;
		if (x == 0 || y == 0) {
			return 0;
		} else {
            divValue = x / y;
		}
		return divValue;
	}
}

