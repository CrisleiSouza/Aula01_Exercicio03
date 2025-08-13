package view;

import controller.Operacoes;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Operacoes op = new Operacoes();
		Scanner scan = new Scanner(System.in);
		int n = 0;
		
		while (op.verificarTamanho(n) != true) {
			System.out.println("Insira o tamanho do vetor: ");
			n = scan.nextInt();
		}
		
		int[] vetor = new int[n];
		for (int i = 0 ; i < n; i++) {
			System.out.println("Insira o " +(i+1)+ " valor do vetor: ");
			vetor[i] = scan.nextInt();
		}
		
		op.verificarVetor(vetor);
		scan.close();
	}

}
