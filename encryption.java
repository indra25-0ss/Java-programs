import java.io.*;
import java.util.Scanner;

class FileEncryptionDecryption {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        try {
            System.out.print("Enter 'e' to encrypt or 'd' to decrypt: ");
            String actionLine = scan.nextLine().trim();
            if (actionLine.isEmpty()) {
                System.out.println("No action provided. Exiting.");
                return;
            }
            char action = actionLine.charAt(0);

            System.out.print("Enter file path to process: ");
            String filePath = scan.nextLine().trim();
            if (filePath.isEmpty()) {
                System.out.println("No file path provided. Exiting.");
                return;
            }

            System.out.print("Enter numeric key (0-255) [default 90]: ");
            String keyLine = scan.nextLine().trim();
            int key = 90;
            if (!keyLine.isEmpty()) {
                try {
                    key = Integer.parseInt(keyLine) & 0xFF;
                } catch (NumberFormatException ex) {
                    System.out.println("Invalid key entered. Using default 90.");
                    key = 90;
                }
            }

            if (action == 'e') {
                String out = filePath + ".enc";
                processFile(filePath, out, key);
                System.out.println("Encrypted: " + out);
            } else if (action == 'd') {
                String out;
                if (filePath.endsWith(".enc")) {
                    out = filePath.substring(0, filePath.length() - 4) + ".dec";
                } else {
                    out = filePath + ".dec";
                }
                processFile(filePath, out, key);
                System.out.println("Decrypted: " + out);
            } else {
                System.out.println("Invalid action. Use 'e' or 'd'.");
            }
        } finally {
            scan.close();
        }
    }

    static void processFile(String inPath, String outPath, int key) {
        File inFile = new File(inPath);
        if (!inFile.exists() || !inFile.isFile()) {
            System.out.println("Input file not found: " + inPath);
            return;
        }

        try (FileInputStream fis = new FileInputStream(inFile);
             FileOutputStream fos = new FileOutputStream(outPath)) {
            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b ^ key);
            }
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
        }
    }
}

