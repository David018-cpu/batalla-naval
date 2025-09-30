/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mundo;

/**
 * Representa un jugador en el juego de Batalla Naval.
 * 
 * Cada jugador tiene su propio tablero, una flota de barcos, y realiza 
 * disparos contra el oponente. La clase gestiona el estado del jugador 
 * incluyendo aciertos, fallos y tiros restantes.
 * 
 *
 * @author David Fernando Romero
 * @author David Gomez
 * @author Sebasrtian Danderin
 * @author Willian Sebastian Lara  
 * @version 1.0
 */
public class Jugador {
    
    /**
     * Nombre identificador del jugador.
     */
    private String nombre;
    
    /**
     * Tablero propio del jugador donde se colocan sus barcos.
     */
    private Tablero tablero;
    
    /**
     * Arreglo que contiene los barcos del jugador.
     * Por defecto, cada jugador tiene 3 barcos.
     */
    private Barco[] barcos;
    
    /**
     * Contador de disparos acertados realizados por el jugador.
     */
    private int aciertos;
    
    /**
     * Contador de disparos fallados (agua) realizados por el jugador.
     */
    private int fallos;
    
    /**
     * Número de tiros disponibles que le quedan al jugador.
     * Inicialmente es 25.
     */
    private int tirosrestantes;
    
    /**
     * Constructor de la clase Jugador.
     * 
     * Inicializa un nuevo jugador con un tablero vacío, 3 barcos colocados
     * aleatoriamente, y 25 tiros disponibles. Los contadores de aciertos
     * y fallos comienzan en 0.
     * 
     * 
     * @param nombre El nombre del jugador
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.tablero = new Tablero();
        this.barcos = new Barco[3]; 
        this.aciertos = 0;
        this.fallos = 0;
        this.tirosrestantes = 25; 
        colocarBarcos(); 
    }
    
    /**
     * Obtiene el nombre del jugador.
     * 
     * @return El nombre del jugador
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Obtiene el tablero del jugador.
     * 
     * @return El tablero donde están colocados los barcos del jugador
     */
    public Tablero getTablero() {
        return tablero;
    }
    
    /**
     * Obtiene el arreglo de barcos del jugador.
     * 
     * @return Arreglo con los 3 barcos del jugador
     */
    public Barco[] getBarcos() {
        return barcos;
    }
    
    /**
     * Obtiene el número de aciertos del jugador.
     * 
     * @return Cantidad de disparos que han impactado barcos enemigos
     */
    public int getAciertos() {
        return aciertos;
    }
    
    /**
     * Obtiene el número de fallos del jugador.
     * 
     * @return Cantidad de disparos que cayeron en agua
     */
    public int getFallos() {
        return fallos;
    }
    
    /**
     * Obtiene el número de tiros restantes del jugador.
     * 
     * @return Cantidad de disparos disponibles que le quedan al jugador
     */
    public int getTirosrestantes() {
        return tirosrestantes;
    }
  
    /**
     * Coloca aleatoriamente los barcos en el tablero del jugador.
     * 
     * Este método genera posiciones aleatorias hasta colocar los 3 barcos
     * en celdas vacías del tablero. Cada barco ocupa una sola celda y se
     * marca con el valor 3 en el tablero.
     * 
     */
    private void colocarBarcos() {
        int colocados = 0;
        while (colocados < 3) {
            int fila = (int) (Math.random() * tablero.getFilas());
            int columna = (int) (Math.random() * tablero.getColumnas());
            if (tablero.getCelda(fila, columna) == 0) {
                Coordenada pos = new Coordenada(fila, columna);
                Barco b = new Barco(pos);
                barcos[colocados] = b;
                
                tablero.setCelda(fila, columna, 3);
                colocados++;
            }
        }
    }
    
    /**
     * Realiza un disparo en el tablero del oponente.
     * 
     * Este método procesa el disparo en las coordenadas especificadas,
     * actualizando el estado del tablero enemigo y los contadores del jugador.
     * Disminuye en 1 los tiros restantes independientemente del resultado.
     * 
     * 
     * @param tableroOponente El tablero del jugador enemigo
     * @param barcosOponente Arreglo de barcos del oponente
     * @param c Coordenada donde se realiza el disparo
     * @return "Hundido" si se impacta un barco, "Agua" si se falla,
     *         o "Repetido" si la celda ya fue disparada anteriormente
     */
    public String disparar(Tablero tableroOponente, Barco[] barcosOponente, Coordenada c) {
        int f = c.getFila();
        int col = c.getColumna();
        int valor = tableroOponente.getCelda(f, col);
        tirosrestantes--;
        
        if (valor == 3) {
            tableroOponente.setCelda(f, col, 2); 
           
            for (Barco b : barcosOponente) {
                if (b != null &&
                    b.getPosicion().getFila() == f &&
                    b.getPosicion().getColumna() == col) {
                    b.setHundido(true);
                }
            }
            aciertos++;
            return "Hundido";
        } else if (valor == 0) {
            tableroOponente.setCelda(f, col, 1); 
            fallos++;
            return "Agua";
        } else {
            return "Repetido";
        }
    }
    
    /**
     * Verifica si todos los barcos del jugador han sido hundidos.
     * 
     * Recorre el arreglo de barcos contando cuántos hay en total y
     * cuántos están hundidos. El jugador pierde cuando todos sus
     * barcos han sido destruidos.
     * 
     * 
     * @return true si todos los barcos del jugador están hundidos,
     *         false en caso contrario
     */
    public boolean todosBarcosHundidos() {
        int barcosTotales = 0;
        int barcosHundidos = 0;
        for (Barco b : barcos) {
            if (b != null) {
                barcosTotales++;
                if (b.Hundido()) {
                    barcosHundidos++;
                }
            }
        }
        
        return barcosTotales > 0 && barcosTotales == barcosHundidos;
    }
}