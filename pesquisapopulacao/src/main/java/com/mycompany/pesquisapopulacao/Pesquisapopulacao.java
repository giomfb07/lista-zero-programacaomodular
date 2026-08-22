/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pesquisapopulacao;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Pesquisapopulacao {

    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 
        int maiorIdade = Integer.MIN_VALUE;
        int menorIdade = Integer.MAX_VALUE;
        int contadorEspecial = 0;
        boolean algumHabitante = false;
 
        System.out.println("----Digite os dados de cada habitante---- ");
        System.out.println("sexo: M/F | olhos: azuis/verdes/castanhos | cabelo: louro/castanho/preto");
        System.out.println("Digite idade -1 para encerrar.");
 
        while (true) {
            System.out.print("Sexo (M/F): ");
            String sexo = es.next();
 
            System.out.print("Cor dos olhos: ");
            String olhos = es.next();
 
            System.out.print("Cor dos cabelos: ");
            String cabelo = es.next();
 
            System.out.print("Idade (-1 para sair): ");
            int idade = es.nextInt();
 
            if (idade == -1) {
                break;
            }
 
            algumHabitante = true;
 
            if (idade > maiorIdade) {
                maiorIdade = idade;
            }
            if (idade < menorIdade) {
                menorIdade = idade;
            }
 
            boolean feminino = sexo.equalsIgnoreCase("F");
            boolean idadeNaFaixa = idade >= 18 && idade <= 35;
            boolean olhosVerdes = olhos.equalsIgnoreCase("verdes");
            boolean cabeloLouro = cabelo.equalsIgnoreCase("louro") || cabelo.equalsIgnoreCase("louros");
 
            if (feminino && idadeNaFaixa && olhosVerdes && cabeloLouro) {
                contadorEspecial++;
            }
        }
 
        if (algumHabitante) {
            System.out.println("Maior idade: " + maiorIdade);
            System.out.println("Menor idade: " + menorIdade);
        } else {
            System.out.println("Nenhum habitante foi cadastrado.");
        }
        System.out.println("Mulheres com 18-35, olhos verdes e cabelos louros: " + contadorEspecial);
 
        es.close();
    }
}
