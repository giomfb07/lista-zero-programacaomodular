/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tresvalores;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Tresvalores {

    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
        int[] v = new int[3];
 
        System.out.print("Digite os valores de x, y e z: ");
        v[0] = es.nextInt(); 
        v[1] = es.nextInt(); 
        v[2] = es.nextInt(); 
 
        int x = v[0], y = v[1], z = v[2];
 
        int maior = Math.max(x, Math.max(y, z));
        int menor = Math.min(x, Math.min(y, z));
        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
 
        int limInf = Math.min(y, z);
        int limSup = Math.max(y, z);
 
        if (x >= limInf && x <= limSup) {
            System.out.println("x está dentro do intervalo [y, z]");
        } else {
            System.out.println("x está fora do intervalo [y, z]");
        }
 
        if (y != 0 && x % y == 0) {
            System.out.println("x é divisível por y");
        } else {
            System.out.println("x NÃO é divisível por y");
        }
 
        if (z != 0 && x % z == 0) {
            System.out.println("x é divisível por z");
        } else {
            System.out.println("x NÃO é divisível por z");
        }
 
        es.close();
    }
}
