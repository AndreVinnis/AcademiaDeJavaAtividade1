package atividade4;
//Faça um programa para pesquisar o valor 8 no vetor dado:
//inteiro vetor[] = {1, 3, 5, 8, 9, 10}

import java.util.Scanner;

// Author: André Vinícius Barros Macambira
public class LocalizaNumero {
	// Corrigir este algoritmo.
	public static void main(String[] args) {
		int vetor[] = {1,2,3,4,5,6,7,8,9,10};
		int numero;
        int posicao = -1;
		boolean achou = false;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número que está sendo procurado: ");
        numero = scanner.nextInt();

		for (int i=0; i<10; i++) {
			if (vetor[i] == numero){
                posicao = i;
				achou = true;
		    }
		}
		if (achou) {
	        System.out.println("Achei");
            // O erro do sistema é que i é uma variável de escopo do for, não existindo uma viável i fora for.
            // Uma solução é separar uma variável, dentro do escopo da função, para armazenar o local do array que está posicionado o 8.
	        System.out.printf("Na Posição %d está localizado do numero %d.", posicao, vetor[posicao]);
		}
        else{
            System.out.println("O número digitado não está na lista");
        }

        scanner.close();
	}
}
