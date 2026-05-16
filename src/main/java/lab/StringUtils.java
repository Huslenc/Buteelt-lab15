package lab;

public class StringUtils {

    /**
     * Өгөгдсөн мөрийг урвуулан буцаана.
     * null оруулбал null буцаана.
     */
    public static String reverse(String input) {
        if (input == null) {
            return null;
        }
        // Unicode code point-уудыг зөв боловсруулахын тулд StringBuilder ашиглана
        return new StringBuilder(input).reverse().toString();
    }

    /**
     * Мөр хоосон эсвэл null эсэхийг шалгана.
     */
    public static boolean isBlank(String input) {
        return input == null || input.trim().isEmpty();
    }

    /**
     * Мөрийн эхний үсгийг томруулна.
     */
    public static String capitalize(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        return Character.toUpperCase(input.charAt(0)) + input.substring(1);
    }
}
