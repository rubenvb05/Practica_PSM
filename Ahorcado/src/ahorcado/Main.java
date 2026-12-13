package ahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BancoPalabras banco = new BancoPalabras();
        String palabra = banco.seleccionarPalabraAleatoria();
        PartidaAhorcado partida = new PartidaAhorcado(palabra);
        
        DibujoAhorcado dibujo = new DibujoAhorcado();

        System.out.println("===JUEGO DEL AHORCADO===");


        while (!partida.estaTerminada()) {
            System.out.println("\n" + dibujo.obtenerDibujo(partida.getErrores()));
            System.out.println("Errores: " + partida.getErrores() + "/" + partida.getMaxErrores());
            
            System.out.println("\nPalabra: " + partida.getPalabraFormateada());
            System.out.println("Introduce una letra: ");
            String entrada = scanner.nextLine().trim();

            if (entrada.length()!=1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Por favor, introduce solo una letra");                
            } else {
                char letra = entrada.charAt(0);
                if (partida.probarLetra(letra)) {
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
        scanner.close();
    }
}
