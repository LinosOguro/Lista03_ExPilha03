package view;

import controller.Palindromo;
import java.util.Scanner;


public class Principal {

	public static void main(String[] args) {
		Palindromo pa = new Palindromo();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Insira uma string: ");
		String string = sc.next();
		
		String invertido = pa.inverterString(string);
		boolean palindromo = pa.compararString(string, invertido);
		
		if (palindromo) {
			System.out.println("É palindromo");
		} else {
			System.out.println("Não é palindromo");
		}

		sc.close();
	}
}
