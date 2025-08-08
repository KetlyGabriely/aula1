package revisao;

import java.util.ArrayList;
import java.util.Scanner;

public class ativ1 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner (System.in);
		
		int quantidade;
		int soma = 0;
		
		ArrayList<Integer> numeros = new ArrayList<Integer> ();
		
		System.out.println("Informe quantos números você deseja informar: ");
		quantidade = ler.nextInt();
		
		for (int i = 0; i < quantidade; i++) {
			System.out.println("Informe o " + i + "º número: ");
			numeros.add(ler.nextInt());
			soma += numeros.get(i);
		}
		
		System.out.println("A soma dos números é " + soma);
		
		ler.close();
	}

}
