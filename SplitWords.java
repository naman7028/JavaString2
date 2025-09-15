import java.util.Scanner;

public class SplitWords {

    // Method to find length manually
    public static int customLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    // Custom split
    public static String[] customSplit(String str) {
        int len = customLength(str);
        int spaces = 0;

        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') spaces++;
        }

        String[] words = new String[spaces + 1];
        int wordIndex = 0;
        String word = "";

        for (int i = 0; i < len; i++) {
            if (str.charAt(i) != ' ') {
                word += str.charAt(i);
            } else {
                words[wordIndex++] = word;
                word = "";
            }
        }
        words[wordIndex] = word;
        return words;
    }

    // Compare arrays
    public static boolean compareArrays(String[] arr1, String[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String[] custom = customSplit(str);
        String[] builtin = str.split(" ");

        System.out.println("Custom Split:");
        for (String w : custom) System.out.println(w);

        System.out.println("\nBuilt-in Split:");
        for (String w : builtin) System.out.println(w);

        System.out.println("\nAre both equal? " + compareArrays(custom, builtin));

        sc.close();
    }
}
