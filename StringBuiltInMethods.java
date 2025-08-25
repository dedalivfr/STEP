public class StringBuiltInMethods {
    public static void main(String[] args) {
        String sampleText = " Java Programming is Fun and Challenging! ";
        System.out.println("Original String: \"" + sampleText + "\"");
        System.out.println("1. Original length (with spaces): " + sampleText.length());
        String trimmed = sampleText.trim();
        System.out.println("2. Trimmed length (without leading/trailing spaces): " + trimmed.length());
        System.out.println("3. Character at index 5: " + sampleText.charAt(5));
        String substring = trimmed.substring(5, 16);
        System.out.println("4. Extracted substring: " + substring);
        int funIndex = trimmed.indexOf("Fun");
        System.out.println("5. Index of \"Fun\": " + funIndex);
        System.out.println("6. Contains \"Java\": " + trimmed.contains("Java"));
        System.out.println("7. Starts with \"Java\": " + trimmed.startsWith("Java"));
        System.out.println("8. Ends with '!': " + trimmed.endsWith("!"));
        System.out.println("9. Uppercase: " + trimmed.toUpperCase());
        System.out.println("10. Lowercase: " + trimmed.toLowerCase());
        int vowelCount = countVowels(trimmed);
        System.out.println("Vowel count: " + vowelCount);
        System.out.println("Occurrences of 'a':");
        findAllOccurrences(trimmed, 'a');
    }
    public static int countVowels(String text) {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }
    public static void findAllOccurrences(String text, char target) {
        boolean found = false;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                System.out.println("Found '" + target + "' at index: " + i);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Character '" + target + "' not found.");
        }
    }
}
