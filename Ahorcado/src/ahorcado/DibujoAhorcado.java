package ahorcado;

public class DibujoAhorcado {
    private static final String[] DIBUJOS={
        "  .---.\n" +
        "  |   |\n" +
        "      |\n" +
        "      |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        "  .---.\n" +
        "  |   |\n" +
        "  o   |\n" +
        "      |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        "  .---.\n" +
        "  |   |\n" +
        "  o   |\n" +
        "  |   |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        "  .---.\n" +
        "  |   |\n" +
        "  o   |\n" +
        " /|   |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        "  .---.\n" +
        "  |   |\n" +
        "  o   |\n" +
        " /|\\  |\n" +
        "      |\n" +
        "      |\n" +
        "=========",

        "  .---.\n" +
        "  |   |\n" +
        "  o   |\n" +
        " /|\\  |\n" +
        " /    |\n" +
        "      |\n" +
        "=========",

        "  .---.\n" +
        "  |   |\n" +
        "  o   |\n" +
        " /|\\  |\n" +
        " / \\  |\n" +
        "      |\n" +
        "========="
    };
    public String obtenerDibujo(int errores) {
        int indice = errores;
        if(indice<0) {
            indice = 0;
        }
        else if(indice>=DIBUJOS.length) {
            indice = DIBUJOS.length-1;
        }
        return DIBUJOS[indice];
    }
}
