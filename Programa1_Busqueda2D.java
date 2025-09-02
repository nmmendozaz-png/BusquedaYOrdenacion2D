/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
public class Programa1_Busqueda2D {

    // Método para buscar un valor en la matriz
    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == valor) {
                    return new int[]{i, j}; // posición encontrada
                }
            }
        }
        return new int[]{-1, -1}; // no encontrado
    }

    public static void main(String[] args) {
        int[][] matriz = {
            {5, 8, 12},
            {3, 7, 9},
            {15, 2, 6}
        };

        int valorBuscado = 7;
        int[] posicion = buscarValor(matriz, valorBuscado);

        if (posicion[0] != -1) {
            System.out.println("Valor " + valorBuscado + " encontrado en posición: [" + posicion[0] + ", " + posicion[1] + "]");
        } else {
            System.out.println("Valor " + valorBuscado + " no encontrado en la matriz.");
        }
    }
}

/**
 *
 * @author USER
 */
