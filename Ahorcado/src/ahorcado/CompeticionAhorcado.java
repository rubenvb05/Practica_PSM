package ahorcado;

public class CompeticionAhorcado {

    private final String jugador1;
    private final String jugador2;
    private int rondaActual;

    public CompeticionAhorcado(String jugador1, String jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.rondaActual = 1;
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