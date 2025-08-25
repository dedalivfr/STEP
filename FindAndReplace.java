import java.util.*;
public class FindAndReplace {
    public static int[] findOccurrences(String text, String sub) {
        List<Integer> positions = new ArrayList<>();
        int index = text.indexOf(sub);
        while (index != -1) {
            positions.add(index);
            index = text.indexOf(sub, index + sub.length());
        }
        int[] result = new int[positions.size()];
        for (int i = 0; i < positions.size(); i++) result[i] = positions.get(i);
        return result;
    }
    public static String manualReplace(String text, String sub, String rep) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            if (i <= text.length() - sub.length() && text.substring(i, i + sub.length()).equals(sub)) {
                sb.append(rep);
                i += sub.length();
            } else {
                sb.append(text.charAt(i));
                i++;
            }
        }
        return sb.toString();
    }
    public static boolean compareResults(String manual, String text, String sub, String rep) {
        String builtin = text.replace(sub, rep);
        return manual.equals(builtin);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter main text: ");
        String text = sc.nextLine();
        System.out.println("Enter substring to find: ");
        String sub = sc.nextLine();
        System.out.println("Enter replacement string: ");
        String rep = sc.nextLine();
        int[] occ = findOccurrences(text, sub);
        System.out.print("Occurrences at positions: ");
        for (int pos : occ) {
            System.out.print(pos + " ");
        }
        System.out.println();
        String manualResult = manualReplace(text, sub, rep);
        boolean isSame = compareResults(manualResult, text, sub, rep);
        System.out.println("Manual Result: " + manualResult);
        System.out.println("Built-in Result: " + text.replace(sub, rep));
        System.out.println("Are both results same? " + isSame);
        sc.close();
    }
}

