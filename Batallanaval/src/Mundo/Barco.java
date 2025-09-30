/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mundo;

/**
 * Representa un barco en el juego de Batalla Naval.
 * 
 * Cada barco ocupa una única posición en el tablero y puede estar
 * en estado flotante o hundido. Los barcos son los objetivos principales
 * que los jugadores deben hundir para ganar la partida.
 * 
 * 
 * @author David Fernando Romero
 * @author David Gomez
 * @author Sebasrtian Danderin
 * @author Willian Sebastian Lara  
 * @version 1.0
 */
public class Barco {
    
    /**
     * Coordenada que indica la posición del barco en el tablero.
     * Define la fila y columna exacta donde está ubicado el barco.
     */
    private Coordenada posicion;
    
    /**
     * Estado del barco que indica si ha sido hundido o no.
     * true si el barco ha recibido un impacto y está hundido,
     * false si el barco sigue flotando.
     */
    private boolean hundido;
    
    /**
     * Constructor de la clase Barco.
     * 
     * Crea un nuevo barco en la posición especificada. El barco
     * se inicializa en estado flotante (no hundido).
     * 
     * 
     * @param posicion La coordenada donde se ubicará el barco en el tablero
     */
    public Barco(Coordenada posicion) {
        this.posicion = posicion;
        this.hundido = false;
    }
    
    /**
     * Obtiene la posición del barco en el tablero.
     * 
     * @return La coordenada que indica dónde está ubicado el barco
     */
    public Coordenada getPosicion() {
        return posicion;
    }
    
    /**
     * Verifica si el barco está hundido.
     * 
     * @return true si el barco ha sido hundido, false si sigue flotando
     */
    public boolean Hundido() {
        return hundido;
    }
    
    /**
     * Establece el estado de hundimiento del barco.
     * 
     * Este método se utiliza para marcar un barco como hundido
     * cuando recibe un impacto exitoso del oponente.
     * 
     * 
     * @param hundido true para marcar el barco como hundido,
     *                false para dejarlo flotando
     */
    public void setHundido(boolean hundido) {
        this.hundido = hundido;
    }
}