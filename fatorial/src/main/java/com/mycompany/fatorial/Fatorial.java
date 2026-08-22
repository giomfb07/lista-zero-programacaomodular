/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fatorial;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Fatorial {

    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 
        System.out.print("Digite um valor inteiro: ");
        int x = es.nextInt();
 
        if (x < 0) {
            System.out.println("Fatorial não definido para números negativos.");
        } else {
            long fatorial = 1;
            for (int i = 2; i <= x; i++) {
                fatorial *= i;
            }
            System.out.println(x + "! = " + fatorial);
        }
 
        es.close();
    }
}
