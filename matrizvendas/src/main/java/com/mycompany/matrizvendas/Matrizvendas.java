/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matrizvendas;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Matrizvendas {

    static final int MESES = 12;
    static final int SEMANAS = 4;
 
    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 
        String[] nomesMeses = {
            "janeiro", "fevereiro", "março", "abril", "maio", "junho",
            "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"
        };
 
        double[][] vendas = new double[MESES][SEMANAS];
 
        System.out.println("Digite os valores vendidos em cada semana de cada mes: ");
        for (int mes = 0; mes < MESES; mes++) {
            System.out.println("Mês: " + nomesMeses[mes]);
            for (int semana = 0; semana < SEMANAS; semana++) {
                System.out.print("  Semana " + (semana + 1) + ": ");
                vendas[mes][semana] = es.nextDouble();
            }
        }
 
        double totalAno = 0.0;
        double[] totalPorSemanaGlobal = new double[SEMANAS];
 
        System.out.println("\n ----TOTAL VENDIDO EM CADA MES---- ");
        for (int mes = 0; mes < MESES; mes++) {
            double totalMes = 0.0;
            for (int semana = 0; semana < SEMANAS; semana++) {
                totalMes += vendas[mes][semana];
                totalPorSemanaGlobal[semana] += vendas[mes][semana];
            }
            totalAno += totalMes;
            System.out.printf("%s: R$ %.2f%n", nomesMeses[mes], totalMes);
        }
 
        System.out.println("\n ----TOTAL VENDIDO EM CADA SEMANA---- ");
        for (int semana = 0; semana < SEMANAS; semana++) {
            System.out.printf("Semana %d: R$ %.2f%n", (semana + 1), totalPorSemanaGlobal[semana]);
        }
 
        System.out.printf("%nTotal vendido pela loja no ano: R$ %.2f%n", totalAno);
 
        es.close();
    }
}
