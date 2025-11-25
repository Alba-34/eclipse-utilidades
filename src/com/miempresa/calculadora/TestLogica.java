package com.miempresa.calculadora;

public class TestLogica {
	public static void main (String[] args) {
		int numero = 200;
		String categoria = "";
		if (numero >= 100) {
			categoria = "Grande";
		}else if (numero >= 10) {
			categoria = "Mediano";
		}else { 
			categoria = "Pequeño";
	}
		System.out.println("El número " + numero + " es: " + categoria);
	}	
}
