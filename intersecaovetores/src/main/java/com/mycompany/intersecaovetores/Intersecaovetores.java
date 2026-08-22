/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.intersecaovetores;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Intersecaovetores {

    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 
        System.out.print("Digite o número de alunos : ");
        int n = es.nextInt();
 
        int[] prog = new int[n];
        int[] calc = new int[n];
 
        System.out.println("Matrículas dos alunos de Programação Modular: ");
        for (int i = 0; i < n; i++) {
            prog[i] = es.nextInt();
        }
 
        System.out.println("Matrículas dos alunos de Cálculo:");
        for (int i = 0; i < n; i++) {
            calc[i] = es.nextInt();
        }
 
        System.out.println("Alunos matriculados nas duas disciplinas: ");
        boolean encontrouAlguma = false;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (prog[i] == calc[j]) {
                    System.out.println(prog[i]);
                    encontrouAlguma = true;
                    break;
                }
            }
        }
 
        if (!encontrouAlguma) {
            System.out.println("Nenhum aluno em comum.");
        }
 
        es.close();
    }
}
