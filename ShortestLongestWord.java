import java.util.Scanner;

public class ShortestLongestWord {
    // Method to find length of a string without using length()
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {
            return count;
        }
    }

    // Method to split words manually
    public static String[] splitWords(String str) {
        int n = findLength(str);
        int spaceCount = 0;

        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == ' ')
                spaceCount++;
        }

        String[] words = new String[spaceCount + 1];
        int wordIndex = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == ' ') {
                words[wordIndex++] = sb.toString();
                sb.setLength(0);
            } else {
                sb.append(str.charAt(i));
            }
        }
        words[wordIndex] = sb.toString();
        return words;
    }

    // Method to create 2D array of words and lengths
    public static String[][] wordsWithLength(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    // Method to find shortest and longest words
    public static String[] findShortestLongest(String[][] arr) {
        String shortest = arr[0][0];
        String longest = arr[0][0];
        int minLen = Integer.parseInt(arr[0][1]);
        int maxLen = Integer.parseInt(arr[0][1]);

        for (int i = 1; i < arr.length; i++) {
            int len = Integer.parseInt(arr[i][1]);
            if (len < minLen) {
                minLen = len;
                shortest = arr[i][0];
            }
            if (len > maxLen) {
                maxLen = len;
                longest = arr[i][0];
            }
        }
        return new String[]{shortest, longest};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[][] wordLengths = wordsWithLength(words);
        String[] result = findShortestLongest(wordLengths);

        System.out.println("Shortest word: " + result[0]);
        System.out.println("Longest word: " + result[1]);

        sc.close();
    }
}
