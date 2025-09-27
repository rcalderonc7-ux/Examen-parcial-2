/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package evaluacion2709;

import java.util.Scanner;

/**
 *
 * @author David Calderon
 */
public class EVALUACION2709 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
   public class PrimeraOperacion {
    public static void main(String[] args) {
        // Matrices dadas en el examen
        int[][] A = {
            {2, 3, 1},
            {4, 0, 5}
        };

        int[][] B = {
            {0, 4, 3},
            {1, 6, 2}
        };

        // Matriz resultado
        int[][] resultado = new int[A.length][A[0].length];

        // Calcular (2A) + (3B)
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[0].length; j++) {
                resultado[i][j] = (2 * A[i][j]) + (3 * B[i][j]);
            }
        }

        // Mostrar resultado
        System.out.println("Resultado de (2A) + (3B):");
        for (int i = 0; i < resultado.length; i++) {
            for (int j = 0; j < resultado[0].length; j++) {
                System.out.print(resultado[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
    }
    

