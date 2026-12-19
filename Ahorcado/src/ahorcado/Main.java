package ahorcado;

import java.io.Console;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===JUEGO DEL AHORCADO===");
        System.out.println("1. Un jugador (contra el sistema)");
        System.out.println("2. Dos jugadores (competicion)");
        System.out.print("Elige un modo (1 o 2): ");
        String opcion = scanner.nextLine().trim();

        if (opcion.equals("2")) {
            jugarDosJugadores(scanner);
        } else {
            jugarUnJugador(scanner);
        }

        scanner.close();
    }

    private static void jugarUnJugador(Scanner scanner) {
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        DibujoAhorcado dibujo = new DibujoAhorcado();

        jugarRonda(scanner, partida, dibujo);
    }

    private static void jugarDosJugadores(Scanner scanner) {
        System.out.print("Nombre del Jugador 1: ");
        String j1 = scanner.nextLine().trim();
        if (j1.isEmpty()) {
            j1 = "Jugador 1";
        }
        System.out.print("Nombre del Jugador 2: ");
        String j2 = scanner.nextLine().trim();
        if (j2.isEmpty()) {
            j2 = "Jugador 2";
        }

        CompeticionAhorcado competicion = new CompeticionAhorcado(j1, j2);
        DibujoAhorcado dibujo = new DibujoAhorcado();

        System.out.println("\n=== COMPETICION AL MEJOR DE 5 ===");

        while (!competicion.haTerminado()) {
            System.out.println("\n--- RONDA " + competicion.getRondaActual() + " ---");
            System.out.println("Marcador actual: " + competicion.getMarcador());
            System.out.println("Propone palabra: " + competicion.getJugadorQuePropone());
            System.out.println("Adivina: " + competicion.getJugadorQueAdivina());

            String palabra = leerPalabraOculta(scanner, competicion.getJugadorQuePropone());
            PartidaAhorcado partida = new PartidaAhorcado(palabra);
            boolean adivinada = jugarRonda(scanner, partida, dibujo);

            String ganadorRonda = competicion.registrarResultadoRonda(adivinada);
            System.out.println("Punto para: " + ganadorRonda);
            System.out.println("Marcador: " + competicion.getMarcador());
        }

        System.out.println("\n=== FIN DE LA COMPETICION ===");
        System.out.println("Marcador final: " + competicion.getMarcador());
        System.out.println("Ganador: " + competicion.getGanador());
    }

    private static String leerPalabraOculta(Scanner scanner, String nombreProponente) {
        Console consola = System.console();
        String palabra = "";

        while (!CompeticionAhorcado.esPalabraValida(palabra)) {
            if (consola != null) {
                char[] oculta = consola.readPassword(nombreProponente + ", escribe la palabra secreta (oculta): ");
                palabra = (oculta == null) ? "" : new String(oculta).trim();
            } else {
                System.out.print(nombreProponente + ", escribe la palabra secreta: ");
                palabra = scanner.nextLine().trim();
            }

            if (!CompeticionAhorcado.esPalabraValida(palabra)) {
                System.out.println("La palabra solo puede contener letras y no puede estar vacia.");
            }
        }
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
        return palabra;
    }

    private static boolean jugarRonda(Scanner scanner, PartidaAhorcado partida, DibujoAhorcado dibujo) {
        while (!partida.estaTerminada()) {
            System.out.println("\n" + dibujo.obtenerDibujo(partida.getErrores()));
            System.out.println("Errores: " + partida.getErrores() + "/" + partida.getMaxErrores());
            if (!partida.getLetrasUsadas().isEmpty()) {
                System.out.println("Letras usadas: " + partida.getLetrasUsadas());
            }

            System.out.println("\nPalabra: " + partida.getPalabraFormateada());
            System.out.println("Introduce una letra: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.length()!=1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Por favor, introduce solo una letra");
            } else {
                char letra = entrada.charAt(0);
                if (partida.letraYaIntroducida(letra)) {
                    System.out.println("Esa letra ya la has introducido. No consume intento.");
                } else if (partida.probarLetra(letra)) {
                    System.out.println("Letra acertada");
                } else {
                    System.out.println("Letra equivocada");
                }
            }
        }
        System.out.println("\n" + dibujo.obtenerDibujo(partida.getErrores()));
        System.out.println("Palabra: " + partida.getPalabraFormateada());

        if(partida.haGanado()){
            System.out.println("\nHas adivinado la palabra: " + partida.getPalabraSecreta());
        } else{
            System.out.println("\nHas perdido. La palabra era: " + partida.getPalabraSecreta());
        }
        return partida.haGanado();
    }
}