import java.util.Scanner;

public class SplitWithoutMethod {

    // Count words
    public static int countWords(String str) {
        int count = 1;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                count++;
            }
        }

        return count;
    }

    // Split manually using charAt()
    public static String[] splitText(String str) {
        int words = countWords(str);
        String[] result = new String[words];

        int start = 0, index = 0;

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                result[index++] = str.substring(start, i);
                start = i + 1;
            }
        }

        // last word
        result[index] = str.substring(start);

        return result;
    }

    // Compare two string arrays
    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String[] manual = splitText(str);
        String[] builtin = str.split(" ");

        System.out.println("Manual Split:");
        for (String word : manual) {
            System.out.println(word);
        }

        System.out.println("\nBuilt-in Split:");
        for (String word : builtin) {
            System.out.println(word);
        }

        System.out.println("\nAre both equal? " + compareArrays(manual, builtin));
    }
}
