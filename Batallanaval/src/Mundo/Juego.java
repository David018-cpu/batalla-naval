/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mundo;

/**
 * Representa la lógica principal del juego de Batalla Naval.
 * 
 * Esta clase controla el flujo del juego entre un jugador humano y la máquina,
 * gestionando los turnos, validando las condiciones de finalización y 
 * determinando el ganador de la partida.
 * 
 * 
 * @author David Fernando Romero
 * @author David Gomez
 * @author Sebasrtian Danderin
 * @author Willian Sebastian Lara  
 * @version 1.0
 */
public class Juego {
    
    /**
     * Jugador humano que participa en la partida.
     */
    private Jugador jugador;
    
    /**
     * Jugador controlado por la máquina (oponente automático).
     */
    private Jugador maquina;
    
    /**
     * Indica de quién es el turno actual.
     * true si es el turno del jugador humano, false si es turno de la máquina.
     */
    private boolean turnoJugador;
    
    /**
     * Constructor de la clase Juego.
     * 
     * Inicializa una nueva partida creando al jugador humano con el nombre
     * proporcionado y a la máquina con el nombre "Maquina". El juego
     * comienza con el turno del jugador humano.
     * 
     * 
     * @param nombreJugador El nombre del jugador humano
     */
    public Juego(String nombreJugador) {
        this.jugador = new Jugador(nombreJugador);
        this.maquina = new Jugador("Maquina");
        this.turnoJugador = true; 
    }
    
    /**
     * Ejecuta un turno del juego realizando un disparo.
     * 
     * Dependiendo de quién tenga el turno actual (jugador o máquina),
     * se realiza un disparo en las coordenadas especificadas sobre el
     * tablero del oponente. Después de ejecutar el disparo, el turno
     * cambia automáticamente al otro jugador.
     * 
     * 
     * @param c Coordenada donde se realizará el disparo
     * @return "Hundido" si el disparo impactó un barco,
     *         "Agua" si el disparo falló,
     *         "Repetido" si la coordenada ya fue disparada anteriormente
     */
    public String jugarTurno(Coordenada c) {
        String resultado;
        if (turnoJugador) {
            resultado = jugador.disparar(maquina.getTablero(), maquina.getBarcos(), c);
        } else {
            resultado = maquina.disparar(jugador.getTablero(), jugador.getBarcos(), c);
        }
        // cambiar turno
        if (turnoJugador) {
            turnoJugador = false;
        } else {
            turnoJugador = true;
        }
        return resultado;
    }
    
    /**
     * Verifica si el juego ha terminado.

     * El juego finaliza bajo cualquiera de las siguientes condiciones:

     * El jugador se queda sin tiros disponibles
     * La máquina se queda sin tiros disponibles
     * Todos los barcos del jugador han sido hundidos
     * Todos los barcos de la máquina han sido hundidos

     * @return true si el juego ha finalizado, false si aún continúa
     */
    public boolean terminado() {
        return jugador.getTirosrestantes() == 0 
               || maquina.getTirosrestantes() == 0
               || jugador.todosBarcosHundidos()
               || maquina.todosBarcosHundidos();
    }
    
    /**
     * Determina el ganador de la partida.

     * La lógica para determinar el ganador es la siguiente:

     * Si todos los barcos de la máquina están hundidos, gana el jugador
     * Si todos los barcos del jugador están hundidos, gana la máquina
     * Si ninguno hundió todos los barcos, gana quien tenga más aciertos
     * Si ambos tienen los mismos aciertos, hay empate

     * @return El nombre del jugador ganador, "Maquina" si gana la máquina,
     *         o "Empate" si ambos tienen el mismo desempeño
     */
    public String getGanador() {
        if (maquina.todosBarcosHundidos()) {
            return jugador.getNombre();
        } else if (jugador.todosBarcosHundidos()) {
            return maquina.getNombre();
        } else if (jugador.getAciertos() > maquina.getAciertos()) {
            return jugador.getNombre();
        } else if (maquina.getAciertos() > jugador.getAciertos()) {
            return maquina.getNombre();
        } else {
            return "Empate";
        }
    }
    
    /**
     * Obtiene la instancia del jugador humano.
     * 
     * @return El jugador humano de la partida
     */
    public Jugador getJugador() {
        return jugador;
    }
    
    /**
     * Obtiene la instancia del jugador máquina.
     * 
     * @return El jugador controlado por la máquina
     */
    public Jugador getMaquina() {
        return maquina;
    }
    
    /**
     * Verifica si es el turno del jugador humano.
     * 
     * @return true si es el turno del jugador humano,
     *         false si es el turno de la máquina
     */
    public boolean TurnoJugador() {
        return turnoJugador;
    }
}