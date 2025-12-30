import java.util.Scanner;

class Palindrome {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a string to check if it's a palindrome: ");
        String input = scan.nextLine();
        
        String reversed = "";
        int length = input.length();

        for (int i = length - 1; i >= 0; i--) {
            reversed += input.charAt(i);
        }

        if (input.equalsIgnoreCase(reversed)) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }
    }
}