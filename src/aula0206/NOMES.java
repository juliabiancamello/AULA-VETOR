package aula0206;

import java.util.Scanner;

public class NOMES {
	public static void main(String[] args) {
	Scanner leitor = new Scanner(System.in);
	String[] nomes = new String[5];
	leitor.close();
	
	for (int i = 0; i < nomes.length; i++) {
		System.out.print("Digite o " + (i + 1) + "º nome: ");
		nomes[i] = leitor.nextLine();
		
	} for (int i = 0; i < nomes.length; i++) {
	    System.out.println("Posição [" + i + "]: " + nomes[i]);
	    
	}

	    
	}
	
}
