/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.paresimpares;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Paresimpares {

    public static void main(String[] args) {
       Scanner es = new Scanner(System.in);
        final int TAMANHO = 6;
        int[] numeros = new int[TAMANHO];
 
        System.out.println("Digite " + TAMANHO + " números inteiros: ");
        for (int i = 0; i < TAMANHO; i++) {
            numeros[i] = es.nextInt();
        }
 
        int somaPares = 0;
        int quantidadeImpares = 0;
 
        System.out.println("\n ----RELATÓRIO---- ");
        System.out.println("Os números pares são: ");
        for (int i = 0; i < TAMANHO; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println("número " + numeros[i] + " na posição " + (i + 1));
                somaPares += numeros[i];
            }
        }
        System.out.println("Soma dos pares = " + somaPares);
 
        System.out.println("\nOs números ímpares são: ");
        for (int i = 0; i < TAMANHO; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println("número " + numeros[i] + " na posição " + (i + 1));
                quantidadeImpares++;
            }
        }
        System.out.println("Quantidade de ímpares = " + quantidadeImpares);
 
        es.close();
    }
}
