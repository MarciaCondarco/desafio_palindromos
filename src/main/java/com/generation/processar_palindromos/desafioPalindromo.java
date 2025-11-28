package com.generation.processar_palindromos;

import java.util.Scanner;

public class desafioPalindromo {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		String palavra;
		
		System.out.println("Digite uma palavra: ");
		palavra = leia.nextLine();
		
		StringBuilder invertida = new StringBuilder(palavra);
		invertida.reverse();
		
		
		System.out.println(invertida);

	}

}
