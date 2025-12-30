import java.util.Scanner;
class FileEncryptionDecryption {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a string to encrypt: ");
        String input = scan.nextLine();
        
        String encrypted = encrypt(input);
        System.out.println("Encrypted string: " + encrypted);
        
        String decrypted = decrypt(encrypted);
        System.out.println("Decrypted string: " + decrypted);
        
        scan.close();
    }

    static String encrypt(String str) {
        StringBuilder encrypted = new StringBuilder();
        for (char c : str.toCharArray()) {
            encrypted.append((char)(c + 3)); // Simple Caesar cipher with shift of 3
        }
        return encrypted.toString();
    }

    static String decrypt(String str) {
        StringBuilder decrypted = new StringBuilder();
        for (char c : str.toCharArray()) {
            decrypted.append((char)(c - 3)); // Reverse the Caesar cipher shift
        }
        return decrypted.toString();
    }
}
