package com.miempresa.calculadora;

public class Calculadora {

public int sumar(int a, int b) {
    return a + b;
}

public int sumaAcumulada(int n) {
    int resultado = 0;

    for (int i = 1; i <= n; i++) {
        resultado += i;
    }

    return resultado;
}
}