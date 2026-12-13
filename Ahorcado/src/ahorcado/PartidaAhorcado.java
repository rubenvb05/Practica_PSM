package ahorcado;

import java.util.Arrays;


public class PartidaAhorcado {

    private final String palabraSecreta;
    private final char[] progreso;
    
    public PartidaAhorcado(String palabraSecreta){
        this.palabraSecreta = palabraSecreta.toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
    }
    
    public String getPalabraFormateada(){
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<progreso.length-1;i++){
            sb.append(progreso[i]);
            if(i<progreso.length-1){
                sb.append(' ');
            }
        }
        return sb.toString();
    }
    
    public String getPalabraSecreta(){
    return palabraSecreta;
    }
}
