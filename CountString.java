import java.util.Scanner;
public class CountString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("type to count: ");
        String type = input.nextLine();

        int uppercaseCount = countUppercase(type);
        int lowercaseCount = countLowercase(type);
        int digitCount = countDigits(type);
        int specialCharCount = countSpecialChars(type);

        System.out.println("the Number of uppercase letters: " + uppercaseCount);
        System.out.println("the Number of lowercase letters: " + lowercaseCount);
        System.out.println("the Number of digits: " + digitCount);
        System.out.println("the Number of special characters: " + specialCharCount);
    }

    public static int countUppercase(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                count++;
            }
        }
        return count;
    }

    public static int countLowercase(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                count++;
            }
        }
        return count;
    }

    public static int countDigits(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= '0' && c <= '9') {
                count++;
            }
        }
        return count;
    }

    public static int countSpecialChars(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (!(c >= 'a' && c <= 'z') &&
                !(c >= 'A' && c <= 'Z') &&
                !(c >= '0' && c <= '9')) {
                count++;
            }
        }
        return count;
    }
}