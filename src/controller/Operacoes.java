package controller;

public class Operacoes {
	
	public Operacoes() {
		super();
	}
	
	public boolean verificarTamanho(int n) {
		if (n < 1 || n > 100) {
			System.out.println("O tamanho do vetor deve estar entre 1 e 100.");
			return false;
		}
		else {
			return true;
		}
	}
	
	public void verificarVetor(int[] vetor) {
		
		for (int valor : vetor) {
			if ((valor % 2) == 0) {
				if ((valor % 10) == 0) {
					System.out.println(valor+ " é par e múltiplo de 10.");
				}
			}
			else {
				System.out.println(valor+ " é ímpar.");
			}
		}

	}
	
}
