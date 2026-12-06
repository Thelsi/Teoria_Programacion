import java.util.StringTokenizer;
public class Tokenizar {
    public static void main(String[] args) {
        String cadena = "1, 4, ana, brigit, guallas, 6";
        StringTokenizer st = new StringTokenizer(cadena, ",");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken().trim());
        }
    }
}
