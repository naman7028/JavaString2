import java.util.Scanner;

public class StringLength {

    // Method to find string length without using length()
    public static int customLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count); // keep checking characters
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count; // stop when index goes out of bounds
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.next();

        int customLen = customLength(str);
        int builtInLen = str.length();

        System.out.println("Custom length: " + customLen);
        System.out.println("Built-in length: " + builtInLen);

        sc.close();
    }
}
