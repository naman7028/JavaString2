import java.util.Scanner;

public class TrimSpaces {
    // Method to find start and end index after trimming spaces
    public static int[] findTrimIndexes(String str) {
        int n = 0;
        try {
            while (true) {
                str.charAt(n);
                n++;
            }
        } catch (Exception e) {
            // length found
        }

        int start = 0;
        int end = n - 1;

        // Trim leading spaces
        while (start < n && str.charAt(start) == ' ') {
            start++;
        }

        // Trim trailing spaces
        while (end >= 0 && str.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    // Method to create substring manually using charAt()
    public static String mySubstring(String str, int start, int end) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i <= end; i++) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    // Method to compare two strings using charAt()
    public static boolean compareStrings(String s1, String s2) {
        int i = 0;
        try {
            while (true) {
                char c1 = s1.charAt(i);
                char c2 = s2.charAt(i);
                if (c1 != c2) return false;
                i++;
            }
        } catch (Exception e) {
            // end of one string
        }

        // if lengths differ
        if (s1.length() != s2.length()) return false;

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string with spaces: ");
        String text = sc.nextLine();

        int[] indexes = findTrimIndexes(text);
        String customTrim = mySubstring(text, indexes[0], indexes[1]);
        String builtInTrim = text.trim();

        System.out.println("Custom Trim: '" + customTrim + "'");
        System.out.println("Built-in Trim: '" + builtInTrim + "'");

        boolean isSame = compareStrings(customTrim, builtInTrim);
        System.out.println("Are both trims same? " + isSame);

        sc.close();
    }
}
