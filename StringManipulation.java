import java.util.*;
public class StringManipulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a sentence with mixed formatting:");
        String input = scanner.nextLine();
        System.out.println("\n=== String Processing ===");
        System.out.println("Original: \"" + input + "\"");
        String trimmed = input.trim();
        System.out.println("1. Trimmed: \"" + trimmed + "\"");
        String replacedSpaces = trimmed.replace(" ", "_");
        System.out.println("2. Spaces replaced with underscores: " + replacedSpaces);
        String noDigits = trimmed.replaceAll("\\d", "");
        System.out.println("3. Removed digits: " + noDigits);
        String[] words = trimmed.split("\\s+");
        System.out.println("4. Split into words: " + Arrays.toString(words));
        String joined = String.join(" | ", words);
        System.out.println("5. Rejoined with '|': " + joined);
        System.out.println("\n=== Additional Processing ===");
        String noPunctuation = removePunctuation(trimmed);
        System.out.println("Removed punctuation: " + noPunctuation);
        String capitalized = capitalizeWords(noPunctuation);
        System.out.println("Capitalized words: " + capitalized);
        String reversedOrder = reverseWordOrder(noPunctuation);
        System.out.println("Reversed word order: " + reversedOrder);
        System.out.println("\nWord Frequency:");
        countWordFrequency(noPunctuation);
        scanner.close();
    }
    public static String removePunctuation(String text) {
        return text.replaceAll("\\p{Punct}", "");
    }
    public static String capitalizeWords(String text) {
        String[] words = text.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1).toLowerCase())
                      .append(" ");
            }
        }
        return result.toString().trim();
    }
    public static String reverseWordOrder(String text) {
        String[] words = text.split("\\s+");
        List<String> list = Arrays.asList(words);
        Collections.reverse(list);
        return String.join(" ", list);
    }
    public static void countWordFrequency(String text) {
        String[] words = text.toLowerCase().split("\\s+");
        Map<String, Integer> frequencyMap = new LinkedHashMap<>();
        for (String word : words) {
            frequencyMap.put(word, frequencyMap.getOrDefault(word, 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}

