/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matamata;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Matamata {

    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);

        char[][] oitavas = {
            {'A', 'B'}, 
            {'C', 'D'}, 
            {'E', 'F'}, 
            {'G', 'H'}, 
            {'I', 'J'}, 
            {'K', 'L'}, 
            {'M', 'N'}, 
            {'O', 'P'}  
        };
 
        int[] golsM = new int[16]; 
        int[] golsN = new int[16];
 
        for (int i = 0; i < 15; i++) {
            int jogo = es.nextInt();
            int m = es.nextInt();
            int n = es.nextInt();
            golsM[jogo] = m;
            golsN[jogo] = n;
        }
 
        char[] vencedor = new char[16]; 

        for (int i = 1; i <= 8; i++) {
            char esquerda = oitavas[i - 1][0];
            char direita = oitavas[i - 1][1];
            vencedor[i] = (golsM[i] > golsN[i]) ? esquerda : direita;
        }
 
        vencedor[9]  = (golsM[9]  > golsN[9])  ? vencedor[1] : vencedor[2];
        vencedor[10] = (golsM[10] > golsN[10]) ? vencedor[3] : vencedor[4];
        vencedor[11] = (golsM[11] > golsN[11]) ? vencedor[5] : vencedor[6];
        vencedor[12] = (golsM[12] > golsN[12]) ? vencedor[7] : vencedor[8];

        vencedor[13] = (golsM[13] > golsN[13]) ? vencedor[9]  : vencedor[10];
        vencedor[14] = (golsM[14] > golsN[14]) ? vencedor[11] : vencedor[12];

        vencedor[15] = (golsM[15] > golsN[15]) ? vencedor[13] : vencedor[14];
 
        System.out.println(vencedor[15]);
 
        es.close();
    }
}
