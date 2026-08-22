/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lojaartesanato;

import java.util.Scanner;

/**
 *
 * @author Usuário
 */
public class Lojaartesanato {

    static final int NUM_OBJETOS = 10;
    static final double SALARIO_FIXO = 545.00;
    static final double PERCENTUAL_COMISSAO = 0.05;
 
    public static void main(String[] args) {
        Scanner es = new Scanner(System.in);
 
        double[] precos = new double[NUM_OBJETOS];
        int[] quantidades = new int[NUM_OBJETOS];
 
        for (int i = 0; i < NUM_OBJETOS; i++) {
            System.out.print("Preço unitário do objeto " + (i + 1) + ": ");
            precos[i] = es.nextDouble();
            System.out.print("Quantidade vendida do objeto " + (i + 1) + ": ");
            quantidades[i] = es.nextInt();
        }
 
        double valorGeralVendas = 0.0;
        int posicaoMaisVendido = 0;
 
        System.out.println("\n ----RELATÓRIO DE VENDAS---- ");
        for (int i = 0; i < NUM_OBJETOS; i++) {
            double valorTotal = precos[i] * quantidades[i];
            valorGeralVendas += valorTotal;
 
            System.out.printf("Objeto %d - Qtd: %d | Valor unitário: R$ %.2f | Valor total: R$ %.2f%n",
                    (i + 1), quantidades[i], precos[i], valorTotal);
 
            if (quantidades[i] > quantidades[posicaoMaisVendido]) {
                posicaoMaisVendido = i;
            }
        }
 
        double comissao = valorGeralVendas * PERCENTUAL_COMISSAO;
        double salarioTotal = SALARIO_FIXO + comissao;
 
        System.out.printf("%n Valor geral das vendas: R$ %.2f%n", valorGeralVendas);
        System.out.printf("Comissão do vendedor: R$ %.2f%n", comissao);
        System.out.printf("Salário total do vendedor: R$ %.2f%n", salarioTotal);
 
        System.out.printf("Objeto mais vendido: posição %d, valor unitário R$ %.2f%n",
                (posicaoMaisVendido + 1), precos[posicaoMaisVendido]);
 
        es.close();
    }
}
