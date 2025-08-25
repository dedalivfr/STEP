import java.util.*;
public class ASCIIProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a string:");
        String input = scanner.nextLine();
        System.out.println("\n=== Character Analysis ===");
        for (char ch : input.toCharArray()) {
            System.out.print("Character: '" + ch + "' | ASCII: " + (int) ch);
            String type = classifyCharacter(ch);
            System.out.print(" | Type: " + type);
            if (Character.isLetter(ch)) {
                char upper = Character.toUpperCase(ch);
                char lower = Character.toLowerCase(ch);
                int diff = (int) lower - (int) upper;
                System.out.print(" | Upper: '" + upper + "' (" + (int) upper + ")");
                System.out.print(" | Lower: '" + lower + "' (" + (int) lower + ")");
                System.out.print(" | ASCII diff: " + diff);
            }
            System.out.println();
        }
        System.out.println("\n=== Toggle Case Demo ===");
        for (char ch : input.toCharArray()) {
            if (Character.isLetter(ch)) {
                System.out.println(ch + " -> " + toggleCase(ch));
            }
        }
        System.out.println("\n=== Caesar Cipher Demo (shift = 3) ===");
        String encrypted = caesarCipher(input, 3);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + caesarCipher(encrypted, -3));
        System.out.println("\n=== ASCII Table (32 to 126) ===");
        displayASCIITable(32, 126);
        System.out.println("\n=== String to ASCII Array ===");
        int[] asciiArray = stringToASCII(input);
        System.out.println(Arrays.toString(asciiArray));
        System.out.println("\n=== ASCII Array to String ===");
        System.out.println(asciiToString(asciiArray));
        scanner.close();
    }
    public static String classifyCharacter(char ch) {
        if (Character.isUpperCase(ch)) return "Uppercase Letter";
        else if (Character.isLowerCase(ch)) return "Lowercase Letter";
        else if (Character.isDigit(ch)) return "Digit";
        else return "Special Character";
    }
    public static char toggleCase(char ch) {
        if (Character.isUpperCase(ch)) {
            return (char) (ch + 32); // A=65, a=97 → difference=32
        } else if (Character.isLowerCase(ch)) {
            return (char) (ch - 32);
        } else {
            return ch;
        }
    }
    public static String caesarCipher(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                result.append((char) ((ch - base + shift + 26) % 26 + base));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    public static void displayASCIITable(int start, int end) {
        for (int i = start; i <= end; i++) {
            System.out.printf("%3d -> %c   ", i, (char) i);
            if ((i - start + 1) % 6 == 0) System.out.println();
        }
        System.out.println();
    }
    public static int[] stringToASCII(String text) {
        int[] ascii = new int[text.length()];
        for (int i = 0; i < text.length(); i++) {
            ascii[i] = (int) text.charAt(i);
        }
        return ascii;
    }
    public static String asciiToString(int[] asciiValues) {
        StringBuilder result = new StringBuilder();
        for (int code : asciiValues) {
            result.append((char) code);
        }
        return result.toString();
    }
}
