package aula0206;

import java.util.Scanner;

public class VETORABC {
	public static void main(String[] args) {
	Scanner leitor = new Scanner(System.in);
	int[] vetorA = new int[5];
	int[] vetorB = new int[5];
	int[] vetorC = new int[10];
	
    System.out.println("--- Dados do Vetor A ---");
	for (int i = 0; i < vetorA.length; i++) {
	System.out.print("Vetor A [" + i + "]: ");
	vetorA[i] = leitor.nextInt();
	vetorC[i] = vetorA[i]; 
	
	}

	 System.out.println("\n--- Dados do Vetor B ---");
	 for (int i = 0; i < vetorB.length; i++) {
	 System.out.print("Vetor B [" + i + "]: ");
	 vetorB[i] = leitor.nextInt();
	          
	 vetorC[i + 5] = vetorB[i]; 
    }

	 System.out.println("\n--- Resultado Final ---");
	        
	 System.out.print("Vetor A: ");
	 imprimirVetor(vetorA);

	 System.out.print("Vetor B: ");
	 imprimirVetor(vetorB);

	 System.out.print("Vetor C (Junção): ");
	 imprimirVetor(vetorC);

	 leitor.close();
	    }

	    public static void imprimirVetor(int[] v) {
	        System.out.print("[ ");
	        for (int num : v) {
	            System.out.print(num + " ");
	        }
	        System.out.println("]");
	    }
	}


