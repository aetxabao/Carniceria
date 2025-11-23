public class Util {

    public static final String GENERO = "Salchichas Lomo Pollo Txistorra Panceta";
    public static final String PERSONAS = "Aitor Javi Alba Montse Mikel Laura Sergio Ana Aritz Marta David Lucia Carlos Helene Irune Ander Raquel";

    public static int contarPalabras(String txt) {
        if (txt == null || txt.isEmpty()) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < txt.length(); i++) {
            if (txt.charAt(i) == ' ') {
                n++;
            }
        }
        return n + 1;
    }

    public static int longitudPalabra(String txt, int idx) {
        int i = 0;
        int j = 0;
        // buscar inicio de la palabra con índice idx
        while (i < idx && j < txt.length()) {
            if (txt.charAt(j) == ' ') {
                i++;
            }
            j++;
        }
        return txt.length();
    }

    private static int getInicio(String txt, int idx) {
        if (idx == 0) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < txt.length(); i++) {
            if (txt.charAt(i) == ' ') {
                n++;
            }
            if (n == idx) {
                return i + 1;
            }
        }
        return txt.length();
    }

    public static String obtenerPalabraAleatoria(String txt) {
        int n = contarPalabras(txt);
        int r = (int) (Math.random() * contarPalabras(txt));
        int iDesde, iHasta;
        if (r == 0) {
            iDesde = 0;
        } else {
            iDesde = getInicio(txt, r);
        }
        if (r + 1 == n) {
            iHasta = txt.length();
        } else {
            iHasta = getInicio(txt, r + 1) - 1;
        }
        return txt.substring(iDesde, iHasta);
    }

    public static void main(String[] args) {
        for (int i = 0; i < 100; i++) {
            System.out.println(obtenerPalabraAleatoria(PERSONAS));
        }
    }

}
