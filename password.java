import java.util.Scanner;

class password {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String pwd = scan.nextLine();
        
        boolean upper = false, lower = false, digit = false, special = false;
        for (char c : pwd.toCharArray()) {
            if (Character.isUpperCase(c)) upper = true;
            else if (Character.isLowerCase(c)) lower = true;
            else if (Character.isDigit(c)) digit = true;
            else if ("!@#$%^&*".indexOf(c) >= 0) special = true;
        }
        
        if (pwd.length() < 8) 
            System.out.println("Weak");
        else if (upper && lower && digit && special) 
            System.out.println("Very Strong");
        else if ((upper && lower && digit) || (upper && lower && special)) 
            System.out.println("Strong");
        else
             System.out.println("Medium");
    }
}
