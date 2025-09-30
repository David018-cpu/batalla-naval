/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mundo;

/**
 * Representa el jugador automático (máquina) en el juego de Batalla Naval.
 * 
 * Esta clase encapsula la lógica del oponente controlado por la computadora,
 * que genera disparos aleatorios sobre el tablero del jugador humano.
 * La máquina utiliza una estrategia de tiro completamente aleatoria.
 * 
 * 
 * @author David Fernando Romero
 * @author David Gomez
 * @author Sebasrtian Danderin
 * @author Willian Sebastian Lara  
 * @version 1.0
 */
public class Maquina {
    
    /**
     * Instancia del jugador que representa a la máquina.
     * Contiene el tablero, barcos y estadísticas del oponente automático.
     */
    private Jugador maquina;
    
    /**
     * Constructor de la clase Maquina.
     * 
     * Inicializa un nuevo jugador automático con el nombre "Maquina".
     * El tablero y los barcos se configuran automáticamente según
     * la lógica definida en la clase Jugador.
     * 
     */
    public Maquina() {
        this.maquina = new Jugador("Maquina");
    }
    
    /**
     * Obtiene la instancia del jugador que representa a la máquina.
     * 
     * @return El jugador controlado por la máquina
     */
    public Jugador getMaquina() {
        return maquina;
    }
    
    /**
     * Genera una coordenada aleatoria para realizar un disparo.
     * 
     * Este método crea un tiro completamente aleatorio dentro de los
     * límites del tablero. La coordenada generada puede apuntar a
     * cualquier celda válida, incluyendo posiciones ya disparadas
     * anteriormente.
     * 
     * 
     * @return Una coordenada aleatoria válida dentro del tablero
     */
    public Coordenada generarTiro() {
        int fila = (int)(Math.random() * maquina.getTablero().getFilas());
        int col = (int)(Math.random() * maquina.getTablero().getColumnas());
        return new Coordenada(fila, col);
    }
}
