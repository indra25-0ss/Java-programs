import java.util.Scanner;
import java.util.Random;

class RandomPassword {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the desired password length: ");
        int length = scan.nextInt();

        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }

        System.out.println("Generated Password: " + password.toString());
        scan.close();
    }
}