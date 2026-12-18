package ahorcado;

public class CompeticionAhorcado {

    private static final int MAX_RONDAS = 5;
    private static final int VICTORIAS_PARA_GANAR = 3;

    private final String jugador1;
    private final String jugador2;
    private int rondaActual;
    private int victoriasJugador1;
    private int victoriasJugador2;

    public CompeticionAhorcado(String jugador1, String jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.rondaActual = 1;
        this.victoriasJugador1 = 0;
        this.victoriasJugador2 = 0;
    }

    public int getRondaActual() {
        return rondaActual;
    }

    public String getJugadorQuePropone() {
        return (rondaActual % 2 != 0) ? jugador1 : jugador2;
    }

    public String getJugadorQueAdivina() {
        return (rondaActual % 2 != 0) ? jugador2 : jugador1;
    }

    public void siguienteRonda() {
        rondaActual++;
    }

    public String registrarResultadoRonda(boolean adivinada) {
        boolean adivinaJugador2 = (rondaActual % 2 != 0);
        String ganadorRonda;
        if (adivinada) {
            if (adivinaJugador2) {
                victoriasJugador2++;
                ganadorRonda = jugador2;
            } else {
                victoriasJugador1++;
                ganadorRonda = jugador1;
            }
        } else {
            if (adivinaJugador2) {
                victoriasJugador1++;
                ganadorRonda = jugador1;
            } else {
                victoriasJugador2++;
                ganadorRonda = jugador2;
            }
        }
        siguienteRonda();
        return ganadorRonda;
    }

    public boolean haTerminado() {
        return victoriasJugador1 >= VICTORIAS_PARA_GANAR
                || victoriasJugador2 >= VICTORIAS_PARA_GANAR
                || rondaActual > MAX_RONDAS;
    }

    public String getMarcador() {
        return jugador1 + " " + victoriasJugador1 + " - " + victoriasJugador2 + " " + jugador2;
    }

    public String getGanador() {
        if (victoriasJugador1 > victoriasJugador2) {
            return jugador1;
        }
        return jugador2;
    }

    public static boolean esPalabraValida(String palabra) {
        if (palabra == null || palabra.isEmpty()) {
            return false;
        }
        for (int i = 0; i < palabra.length(); i++) {
            if (!Character.isLetter(palabra.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}