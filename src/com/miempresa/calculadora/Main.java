package com.miempresa.calculadora;

public class Main {

	public static void main(String[] args) {
	    int sumaTotal = 0;
	    int numerosASumar = 5;
	    
	    for (int i = 1; i <= numerosASumar; i++) {
	    	sumaTotal = sumaTotal + i;
	    }
	    System.out.println("El resultado final es: " + sumaTotal);
	}
	}