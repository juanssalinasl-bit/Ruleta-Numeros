/*
 * Programa para hacer una ruleta con una matriz n*n
 * Autor: Emmanuel Murillo Usuga
 * Fecha: Agosto 2025
 * Licencia: GNU GPL v3
 */

package app;

import javax.swing.JOptionPane;

public class Aplicacion {

    public static void main(String[] args) {
        int filas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de filas (n):"));
        int columnas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de columnas (m):"));

        int[][] matriz = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = (int) (Math.random() * 100); // números 0–99 aleatorios
            }
        }
        JOptionPane.showMessageDialog(null, "Matriz original:\n" + mostrarMatriz(matriz));

        int giros = Integer.parseInt(JOptionPane.showInputDialog("Giros a realizar: "));

        for (int k = 0; k < giros; k++) {
            matriz = girarDerecha(matriz);
        }

        JOptionPane.showMessageDialog(null, "Matriz después de " + giros + " giros:\n" + mostrarMatriz(matriz));
    }

    public static int[][] girarDerecha(int[][] matriz) {
        int filas = matriz.length;
        int columnas = matriz[0].length;
        int[][] nueva = new int[filas][columnas];
        int total = filas * columnas;
        int[] linear = new int[total];
        int index = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                linear[index++] = matriz[i][j];
            }
        }
        int ultimo = linear[total - 1];
        for (int i = total - 1; i > 0; i--) {
            linear[i] = linear[i - 1];
        }
        linear[0] = ultimo;
        index = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                nueva[i][j] = linear[index++];
            }
        }
        return nueva;
    }

    public static String mostrarMatriz(int[][] matriz) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[0].length; j++) {
                sb.append(String.format("%4d", matriz[i][j]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
