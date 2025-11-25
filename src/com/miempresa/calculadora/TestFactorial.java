package com.miempresa.calculadora;

public class TestFactorial {
	
	public static void main (String[] args) {

		int numero = 4;
		long resultado = 1;
		
		for (int i = numero; i > 0; i--) {
			resultado = resultado * i;
		}
		
		System.out.println("El factorial de " + numero + " es: " + resultado);
	}
}
