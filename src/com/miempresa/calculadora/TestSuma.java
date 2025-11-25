package com.miempresa.calculadora;

public class TestSuma {
	
	public static void main (String[] args) {
		
		double numero = 20.0;
		int contador = 0;
		
		while (numero >= 1) {
			contador++;
			numero = numero / 2;
		}
		
		System.out.println("Total de divisiones: " + contador);
	}

}
