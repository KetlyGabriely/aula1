package revisao;

import java.util.ArrayList;
import java.util.Scanner;

public class ativ2 {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		ArrayList<Integer> numeros = new ArrayList<Integer>();
		int qntd;
		
		System.out.println("Informe a quantidade de números que você deseja informar: ");
		qntd = ler.nextInt();
		
		for (int i = 0; i < qntd; i++) {
			System.out.println("Informe o número " + i +": ");
			numeros.add(ler.nextInt());
		}
		
		System.out.println("Números pares: ");
		
		for (int i = 0; i < qntd; i++) {
			if (numeros.get(i) % 2 == 0 ) {
				System.out.println(numeros.get(i));
			}
		}
		
		ler.close();
		
		
		
		
	}

}
