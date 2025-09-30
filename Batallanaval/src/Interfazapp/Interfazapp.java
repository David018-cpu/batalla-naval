
package Interfazapp;

import Mundo.*;
import java.util.Scanner;

/**
 * Clase principal que gestiona la interfaz de usuario del juego Batalla Naval.
 * 
 * Esta clase maneja toda la interacción por consola con el usuario, mostrando
 * las instrucciones del juego, capturando las entradas del jugador, ejecutando
 * los turnos alternados entre jugador y máquina, y mostrando los resultados
 * finales de la partida.
 * 
 * 
 * 
 * @author David Fernando Romero
 * @author David Gomez
 * @author Sebasrtian Danderin
 * @author Willian Sebastian Lara  
 * @version 1.0
 */
public class Interfazapp {

    /**
     * Método principal que inicia y controla el flujo del juego.
     * 
     * Este método ejecuta la siguiente secuencia:
     * 
     * Muestra las instrucciones del juego
     * solicita el nombre del jugador
     * Inicializa una nueva partida
     * Ejecuta el bucle principal alternando turnos entre jugador y máquina
     * Determina y muestra el ganador
     * Presenta las estadísticas finales de ambos jugadores
     * Durante cada turno del jugador:
     * Se muestran ambos tableros (propio y del oponente)
     * Se solicitan las coordenadas de disparo (fila y columna entre 0-4)
     * Se valida que las coordenadas sean correctas
     * Se ejecuta el disparo y se muestra el resultado
     * Durante cada turno de la máquina:
     * Se genera una coordenada aleatoria
     * Se muestra dónde disparó la máquina
     * Se ejecuta el disparo y se muestra el resultado
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\t=== Bienvenido a Batalla Naval ===\t");
        System.out.println("");
        System.out.println("\t__Instruccion para colocar las posiciones__\t");
        System.out.println("");
        System.out.println("-En tu tablero que tiene tu nombre veras tus 3 barcos\n"
                + "los cuales aparecen con el numero 3, listos.");
        System.out.println("");
        System.out.println("-Si no colocas un numero del 0 al 4 Repetiras\n"
                + "tu turno hasta que ingreses una posicion valida para disparar.");
        System.out.println("");
        System.out.println("-Cuando disparas veras que se coloca un 1\n"
                + "esto dice que es agua y si aparece un 2 es porque\n"
                + "hundiste un barco de tu oponente.");
        System.out.println("");
        System.out.println("-Gana el quehunda los tres barcos del oponente!!!");
        System.out.println("");
        System.out.println("Ahora si que empieze el juegooooo!!!!!");
        System.out.print("Ingrese su nombre: ");
        String nombre = sc.nextLine();

        Juego juego = new Juego(nombre);

        while (!juego.terminado()) {
            if (juego.TurnoJugador()) {
                System.out.println("\nTurno de " + juego.getJugador().getNombre());
                int fila, columna;
                Coordenada c;
                do {
                    System.out.println("\n___ TABLERO DE " + juego.getJugador().getNombre() + " ___");
                    imprimirMatriz(juego.getJugador().getTablero().getTablero(), true);
                    System.out.println("___ TABLERO DEL OPONENTE ___");
                    imprimirMatriz(juego.getMaquina().getTablero().getTablero(), false);
                    System.out.print("Ingrese fila (0-4): ");
                    fila = sc.nextInt();
                    System.out.print("Ingrese columna (0-4): ");
                    columna = sc.nextInt();
                    c = new Coordenada(fila, columna);
                } while (!c.validaPosicion(5));

                String resultado = juego.jugarTurno(c);
                System.out.println("Resultado: " + resultado);

                // tablero del jugador
                System.out.println("\n___ TABLERO DE " + juego.getJugador().getNombre() + " ___");
                imprimirMatriz(juego.getJugador().getTablero().getTablero(), true);

               
                System.out.println("___ TABLERO DEL OPONENTE ___");
                imprimirMatriz(juego.getMaquina().getTablero().getTablero(), false);

            } else {
                System.out.println("\nTurno de " + juego.getMaquina().getNombre());
                Coordenada c = new Coordenada(
                        (int)(Math.random() * 5),
                        (int)(Math.random() * 5)
                );
                System.out.println("La maquina dispara en (" + c.getFila() + "," + c.getColumna() + ")");
                String resultado = juego.jugarTurno(c);
                System.out.println("Resultado: " + resultado);

                // tablero de la máquina (con barcos)
                System.out.println("\n___ TABLERO DE " + juego.getMaquina().getNombre() + " ___");
                imprimirMatriz(juego.getMaquina().getTablero().getTablero(), true);

                // tablero del oponente (sin barcos)
                System.out.println("--- TABLERO DEL OPONENTE ---");
                imprimirMatriz(juego.getJugador().getTablero().getTablero(), false);
            }
        }

        System.out.println("\n=== JUEGO TERMINADO ===");
        System.out.println("Ganador: " + juego.getGanador());

        // estadísticas finales
        System.out.println("\n___ Estadisticas ___");
        System.out.println(juego.getJugador().getNombre() +
                " - Aciertos: " + juego.getJugador().getAciertos() +
                ", Fallos: " + juego.getJugador().getFallos() +
                ", Tiros restantes: " + juego.getJugador().getTirosrestantes());
        System.out.println("Maquina - Aciertos: " + juego.getMaquina().getAciertos() +
                ", Fallos: " + juego.getMaquina().getFallos() +
                ", Tiros restantes: " + juego.getMaquina().getTirosrestantes());
    }

    /**
     * Imprime una matriz del tablero en la consola de forma legible.

     * Este método formatea y muestra el tablero en formato de cuadrícula,
     * con la opción de ocultar o mostrar los barcos según el contexto.
     * Cuando se ocultan los barcos (tablero del oponente), las celdas con
     * valor 3 se muestran como 0 para mantener la estrategia del juego.

     * Valores mostrados en el tablero:

     * 0 = Agua sin disparar (o barco oculto en tablero enemigo)
     * 1 = Agua disparada (fallo)
     * 2 = Barco hundido
     * 3 = Barco sin hundir (solo visible en tablero propio)

     * @param matriz La matriz bidimensional que representa el tablero a imprimir
     * @param mostrarBarcos true para mostrar los barcos (valor 3),
     *                      false para ocultarlos mostrándolos como agua (0)
     */
    private static void imprimirMatriz(int[][] matriz, boolean mostrarBarcos) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                int val = matriz[i][j];
                if (!mostrarBarcos && val == 3) {
                    System.out.print("0\t"); // oculta barcos
                } else {
                    System.out.print(val + "\t");
                }
            }
            System.out.println();
        }
    }
}