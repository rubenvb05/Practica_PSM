package ahorcado;

import java.util.Random;


public class BancoPalabras {
    private static final String[] PALABRAS={
    "JAVA", "SOFTWARE", "PROYECTO", "GITHUB", "CARACOLES", "CALIDAD", "EJEMPLO"
    };
    
    private final Random random;
    
    public BancoPalabras(){
    this.random=new Random();
    }
    
    public String seleccionarPalabraAleatoria(){
    return PALABRAS[random.nextInt(PALABRAS.length)];
    }
}
