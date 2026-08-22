/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.uniaovetores;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Uniaovetores {

    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 
        System.out.print("Digite n (tamanho de X): ");
        int n = es.nextInt();
        int[] x = new int[n];
        System.out.println("Digite os elementos de X:");
        for (int i = 0; i < n; i++) {
            x[i] = es.nextInt();
        }
 
        System.out.print("Digite o tamanho de Y: ");
        int m = es.nextInt();
        int[] y = new int[m];
        System.out.println("Digite os elementos de Y: ");
        for (int i = 0; i < m; i++) {
            y[i] = es.nextInt();
        }

        int[] z = new int[n + m];
        int tamZ = 0;

        for (int i = 0; i < n; i++) {
            if (!contem(z, tamZ, x[i])) {
                z[tamZ++] = x[i];
            }
        }

        for (int i = 0; i < m; i++) {
            if (!contem(z, tamZ, y[i])) {
                z[tamZ++] = y[i];
            }
        }
 
        System.out.println("Vetor união Z: ");
        for (int i = 0; i < tamZ; i++) {
            System.out.print(z[i] + " ");
        }
        System.out.println();
 
        es.close();
    }
 
    private static boolean contem(int[] vetor, int tamanho, int valor) {
        for (int i = 0; i < tamanho; i++) {
            if (vetor[i] == valor) {
                return true;
            }
        }
        return false;
    }
}
