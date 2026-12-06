public class Tokenizar2 {
    public static void main(String[] args) {
        //Cadena:Tokenizarla basandose en la coam  Uwu
        String cadena = "1, 4, ana, brigit, guallas, 6";
        String token = "";
        int i = 0;
        while (i < cadena.length()) {
            if (cadena.charAt(i) == ',') {
                System.out.println(token.trim());
                token = "";
            } else {
                token = token + cadena.charAt(i);
            }
            i++;
        }
        //Datos de salida
        System.out.println(token.trim());
    }
}