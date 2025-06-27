import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean isCorrect = false;

        while (!isCorrect) {
            System.out.print("Enter your password: ");
            String password = input.nextLine();
            isCorrect = true;

            if (!isEnough(password)) {
                System.out.println("Password must be at least 8 characters.");
                isCorrect = false;
            }
            if (!isCapital(password)) {
                System.out.println("Password must include an uppercase letter.");
                isCorrect = false;
            }
            if (!isSmall(password)) {
                System.out.println("Password must include a lowercase letter.");
                isCorrect = false;
            }
            if (!isDigit(password)) {
                System.out.println(" Password must include a number.");
                isCorrect = false;
            }
            if (!isSpecialChar(password)) {
                System.out.println(" Password must include a special character (like @, #, !).");
                isCorrect = false;
            }

            if (isCorrect) {
                System.out.println("login successfully!");
            }
        }
    }

    public static boolean isEnough(String password) {
        return password.length() >= 8;
    }

    public static boolean isCapital(String password) {
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (ch >= 'A' && ch <= 'Z') return true;
        }
        return false;
    }

    public static boolean isSmall(String password) {
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (ch >= 'a' && ch <= 'z') return true;
        }
        return false;
    }

    public static boolean isDigit(String password) {
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (ch >= '0' && ch <= '9') return true;
        }
        return false;
    }

    public static boolean isSpecialChar(String password) {
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (!(ch >= 'a' && ch <= 'z') &&
                !(ch >= 'A' && ch <= 'Z') &&
                !(ch >= '0' && ch <= '9')) {
                return true;
            }
        }
        return false;
    }
}