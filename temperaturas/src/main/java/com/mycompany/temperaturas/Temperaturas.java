/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.temperaturas;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Temperaturas {

    public static void main(String[] args) {
      Scanner es = new Scanner(System.in);
 
        String[] meses = {
            "janeiro", "fevereiro", "março", "abril", "maio", "junho",
            "julho", "agosto", "setembro", "outubro", "novembro", "dezembro"
        };
 
        double[] temperaturas = new double[12];
 
        System.out.println("Digite a temperatura média de cada um dos 12 meses: ");
        for (int i = 0; i < 12; i++) {
            System.out.print(meses[i] + ": ");
            temperaturas[i] = es.nextDouble();
        }
 
        int indiceMaior = 0;
        int indiceMenor = 0;
 
        for (int i = 1; i < 12; i++) {
            if (temperaturas[i] > temperaturas[indiceMaior]) {
                indiceMaior = i;
            }
            if (temperaturas[i] < temperaturas[indiceMenor]) {
                indiceMenor = i;
            }
        }
 
        System.out.println("Maior temperatura: " + temperaturas[indiceMaior] + " em " + meses[indiceMaior]);
        System.out.println("Menor temperatura: " + temperaturas[indiceMenor] + " em " + meses[indiceMenor]);
 
        es.close();
    }
}
