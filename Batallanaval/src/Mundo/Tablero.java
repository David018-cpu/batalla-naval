/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mundo;

/**
 * Representa el tablero de juego en la Batalla Naval.
 * 
 * El tablero es una matriz de 5x5 donde se colocan los barcos y se
 * registran los disparos realizados. Cada celda del tablero puede tener
 * diferentes valores que representan su estado actual:
 * 
 * 0 = Celda vacía (agua sin disparar)
 * 1 = Disparo fallado (agua disparada)
 * 2 = Barco hundido
 * 3 = Barco sin hundir
 * 
 * 
 * 
 * @author David Fernando Romero
 * @author David Gomez
 * @author Sebasrtian Danderin
 * @author Willian Sebastian Lara  
 *
 */
public class Tablero {
    
    /**
     * Matriz bidimensional que representa el tablero de juego.
     * Almacena el estado de cada celda según los valores definidos.
     */
    private int[][] tablero;
    
    /**
     * Número de filas del tablero.
     * El valor predeterminado es 5.
     */
    private int filas = 5;
    
    /**
     * Número de columnas del tablero.
     * El valor predeterminado es 5.
     */
    private int columnas = 5;
    
    /**
     * Constructor de la clase Tablero.
     * 
     * Inicializa un tablero de 5x5 con todas las celdas en estado vacío (valor 0).
     * Esto representa agua sin disparar en todas las posiciones del tablero.
     * 
     */
    public Tablero() {
        tablero = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                tablero[i][j] = 0;
            }
        }
    }
    
    /**
     * Obtiene el valor de una celda específica del tablero.
     * 
     * @param fila La fila de la celda a consultar (0-4)
     * @param columna La columna de la celda a consultar (0-4)
     * @return El valor almacenado en la celda: 0 (vacío), 1 (agua disparada),
     *         2 (barco hundido) o 3 (barco sin hundir)
     */
    public int getCelda(int fila, int columna) {
        return tablero[fila][columna];
    }
    
    /**
     * Establece el valor de una celda específica del tablero.
     * 
     * Este método se utiliza para actualizar el estado de una celda,
     * ya sea para colocar un barco, registrar un disparo o marcar
     * un barco como hundido.
     * 
     * 
     * @param fila La fila de la celda a modificar (0-4)
     * @param columna La columna de la celda a modificar (0-4)
     * @param valor El nuevo valor para la celda: 0 (vacío), 1 (agua disparada),
     *              2 (barco hundido) o 3 (barco sin hundir)
     */
    public void setCelda(int fila, int columna, int valor) {
        tablero[fila][columna] = valor;
    }
    
    /**
     * Obtiene el número de filas del tablero.
     * 
     * @return El número de filas (5)
     */
    public int getFilas() {
        return filas;
    }
    
    /**
     * Obtiene el número de columnas del tablero.
     * 
     * @return El número de columnas (5)
     */
    public int getColumnas() {
        return columnas;
    }
    
    /**
     * Obtiene la matriz completa del tablero.
     * 
     * Este método proporciona acceso directo a la matriz bidimensional
     * que representa el tablero, útil para operaciones que requieren
     * visualizar o procesar todo el tablero a la vez.
     * 
     * 
     * @return La matriz bidimensional de enteros que representa el tablero
     */
    public int[][] getTablero() {
        return tablero;
    }
}