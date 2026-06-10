package aula0206;

import java.util.Scanner;

public class VALORESINT {
	public static void main(String[] args) {
	Scanner ler = new Scanner(System.in);
	        
	int[] numeros = new int[5];
	int soma = 0;
	ler.close();
	
	for (int i = 0; i < numeros.length; i++) {
	     System.out.print("Informe o " + (i + 1) + "º valor inteiro: ");
	     numeros[i] = ler.nextInt();
	     
	     soma += numeros[i]; 
	     
	} if (soma > 30) {
	     System.out.println("A soma dos valores é: " + soma);
	     
	} else {
	     System.out.println("A soma foi " + soma + ", portanto não é maior que 30.");
	     
	}

	   
	}
	
}
