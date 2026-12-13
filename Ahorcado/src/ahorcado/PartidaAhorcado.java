package ahorcado;

import java.util.Arrays;


public class PartidaAhorcado {

    private final String palabraSecreta;
    private final char[] progreso;
    
    private static final int MAX_ERRORES=6;
    private int errores;
    
    public PartidaAhorcado(String palabraSecreta){
        this.palabraSecreta = palabraSecreta.toUpperCase();
        this.progreso = new char[this.palabraSecreta.length()];
        Arrays.fill(this.progreso, '_');
        this.errores=0;
    }
    
    public String getPalabraFormateada(){
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<progreso.length;i++){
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
    
    public boolean probarLetra(char letra){
        boolean acierto=false;
        letra = Character.toUpperCase(letra);
        for(int i=0;i<palabraSecreta.length();i++){
            if(palabraSecreta.charAt(i)==letra){
                progreso[i]=letra;
                acierto=true;
            }
        }
        if(!acierto){
            errores++;
        }
    return acierto;
    }
    
    public int getErrores() {
        return errores;
    }

    public int getMaxErrores() {
        return MAX_ERRORES;
    }
    
    public boolean haGanado(){
        return new String(progreso).equals(palabraSecreta);
    }
    
    public boolean haPerdido() {
        return errores >= MAX_ERRORES;
    }
    
    public boolean estaTerminada(){
        return haGanado() || haPerdido();
    }
    
}
