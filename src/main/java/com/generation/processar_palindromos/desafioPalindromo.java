package com.generation.processar_palindromos;

import java.util.Scanner;

public class desafioPalindromo {

	public static void main(String[] args) {
		Scanner leia = new Scanner(System.in);
		
		String palavra;
		
		System.out.println("Digite uma palavra: ");
		palavra = leia.nextLine();
		
		String invertida= new StringBuilder(palavra).reverse().toString(); 
		
		if(palavra.equals(invertida)) {
			System.out.println("é um palindromo!!!");
		}else {
			System.out.println("Neehhh, não é um palindromo");			
		}
		
		leia.close();;
		
		
	}

}
