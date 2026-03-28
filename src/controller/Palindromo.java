package controller;

import br.elinos.pilhaString.PilhaString;

public class Palindromo {

	public String inverterString(String string) {
		PilhaString p = new PilhaString();
		String invertido = "";
		
		for (int i = 0; i < string.length(); i++) {
			p.Push(String.valueOf(string.charAt(i)));
		}
		
		while (!p.isEmpty()) {
			try {
				invertido += p.Pop();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return invertido;
	}
	
	public boolean compararString(String original, String invertido) {
		return original.toLowerCase().equals(invertido);
	}
}
