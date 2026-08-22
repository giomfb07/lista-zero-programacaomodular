/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.correcaoprovas;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Correcaoprovas {
    static final int NUM_QUESTOES = 8;
    static final int NUM_ALUNOS = 10;
    static final int NOTA_MINIMA = 6;
 
    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 
        char[] gabarito = new char[NUM_QUESTOES];
        System.out.println("Digite o gabarito :");
        for (int i = 0; i < NUM_QUESTOES; i++) {
            gabarito[i] = es.next().charAt(0);
        }
 
        int aprovados = 0;
 
        for (int aluno = 1; aluno <= NUM_ALUNOS; aluno++) {
            System.out.print("Número do aluno " + aluno + ": ");
            int numeroAluno = es.nextInt();
 
            System.out.println("Respostas do aluno :");
            int nota = 0;
            for (int q = 0; q < NUM_QUESTOES; q++) {
                char resposta = es.next().charAt(0);
                if (Character.toUpperCase(resposta) == Character.toUpperCase(gabarito[q])) {
                    nota++;
                }
            }
 
            System.out.println("Aluno " + numeroAluno + " - Nota: " + nota);
 
            if (nota >= NOTA_MINIMA) {
                aprovados++;
            }
        }
 
        double percentualAprovacao = (aprovados / (double) NUM_ALUNOS) * 100.0;
        System.out.printf("Porcentagem de aprovação: %.2f%%\n", percentualAprovacao);
 
        es.close();
    }
}
