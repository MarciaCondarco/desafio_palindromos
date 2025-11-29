package com.generation.processar_palindromos;

import java.util.Scanner;

public class desafioPalindromo {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		String palavra;
		
		String invertida = "";
		while(true) {
			System.out.println("Digite uma palavra: ");
			palavra = leia.nextLine();
			
			palavra = palavra.trim().toLowerCase();
			invertida= new StringBuilder(palavra).reverse().toString();
			
			if(palavra.matches(".*\\d.*")) {
				System.out.println("A palavra não pode conter numeros");
				continue;
			}if(palavra.trim().isEmpty()) {
				System.out.println("Você precisa digitar alguma coisa!");
				continue;
			}if(palavra.length() == 1) {
				System.out.println("Digite mais de um caractere!");
				continue;
			}if(palavra.equals(invertida)) {
					System.out.println("é um palindromo!!!");
			}else {
				System.out.println("Neehhh, não é um palindromo");			
			}
				break; 
		}
		leia.close();
		
		
	}

}
