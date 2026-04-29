package atividade3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

// Author: André Vinícius Barros Macambira
public class NumerosInteiros2 {

	   public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);
	        //iniciando variaveis:
	        int saoPares = 0;
	        ArrayList<Integer> numerosPares = new ArrayList<>();
	        
	        //lendo a Quantidade de entrada:
	        System.out.println();
	        System.out.print("Quantos números você deseja digitar: ");
	        int quantidadeDeNumeros = input.nextInt();
	        
	        //Criando vetor recebendo a entrada:
	        int[] numeros = new int[quantidadeDeNumeros];
	        
	        //criando laço for para armazenar as posi��es e armazenar a quantidade de pares:
	        for (int i = 0; i < numeros.length; i++) {
	            System.out.printf("Entre com a posição %d: ", i + 1);
	            numeros[i] = input.nextInt();
	            
	            //contando os pares
	            saoPares += (numeros[i] % 2 == 0) ? 1 : 0;
	            
	            //pegando os valores que s�o pares e armazenando em uma Lista. "esse aqui � um plus":
                //unica maneira que encontrei de adicionar o número a lista de números pares, o ideal era deixar esse if.
                boolean lixo = (numeros[i] % 2 == 0) ? numerosPares.add(numeros[i]) : false;
	        }
	        
	        //imprimindo conforme sintaxe
	        System.out.println();
            String listaDosNumerosDigitados = (numeros.length == 1) ?
                    ("O número digitados é: " + Arrays.toString(numeros) + " ") :
                    ("Os números digitados são: " + Arrays.toString(numeros) + " ");
            System.out.println(listaDosNumerosDigitados);

            String quantidadeDeNumerosPares = (saoPares == 1) ?
                    ("A quantidade de numeros pares é " + saoPares + ".\n" + numerosPares + " é um numero par") :
                    ("Desses números apenas " + saoPares + " são pares.\n" + "Os numeros pares são: " + numerosPares);
           System.out.println(quantidadeDeNumerosPares);
           input.close();
	    }
}
