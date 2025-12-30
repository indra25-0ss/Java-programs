import java.util.Scanner;

class PasswordStrengthChecker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        try {
            System.out.print("Enter a password to check its strength: ");
            String password = scan.nextLine();

            if (password == null || password.isEmpty()) {
                System.out.println("No password entered.");
                return;
            }

            // Basic validation
            if (password.length() < 8) {
                System.out.println("Password is too short. It must be at least 8 characters long.");
                return;
            }

            boolean hasUpper = false;
            boolean hasLower = false;
            boolean hasDigit = false;
            boolean hasSpecial = false;

            for (int i = 0; i < password.length(); i++) {
                char ch = password.charAt(i);
                if (Character.isUpperCase(ch)) hasUpper = true;
                else if (Character.isLowerCase(ch)) hasLower = true;
                else if (Character.isDigit(ch)) hasDigit = true;
                else if (isSpecialCharacter(ch)) hasSpecial = true;
                else {
                    System.out.println("Password contains invalid character: " + ch);
                    return;
                }
            }

            int score = 0;
            if (hasUpper) score++;
            if (hasLower) score++;
            if (hasDigit) score++;
            if (hasSpecial) score++;

            // Evaluate strength
            String strength;
            if (password.length() >= 12 && score == 4) {
                strength = "Very Strong";
            } else if (password.length() >= 8 && score >= 3) {
                strength = "Strong";
            } else if (password.length() >= 8 && score == 2) {
                strength = "Medium";
            } else {
                strength = "Weak";
            }

            System.out.println("Password analysis:");
            System.out.println(" - Length: " + password.length());
            System.out.println(" - Uppercase: " + hasUpper);
            System.out.println(" - Lowercase: " + hasLower);
            System.out.println(" - Digit: " + hasDigit);
            System.out.println(" - Special character: " + hasSpecial);
            System.out.println("=> Strength: " + strength);
        } finally {
            scan.close();
        }
    }

    static boolean isSpecialCharacter(char ch) {
        String specials = "!@#$%^&*()-_=+[]{};:'\"\\|,<.>/?`~";
        return specials.indexOf(ch) >= 0;
    }
}