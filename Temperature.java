import java.util.Scanner;

class Temperature {
    public static void main(String args[]) {
        double C, F;

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter the Temperature in Celsius: ");
        double inputC = scan.nextDouble();

        System.out.print("Enter the Temperature in Fahrenheit: ");
        double inputF = scan.nextDouble();

        
        F = (inputC * 1.8) + 32;       
        C = (inputF - 32) * 5 / 9;

        System.out.println("The Temperature in Fahrenheit (from Celsius): " + F + " ° ");
        System.out.println(" The Temperature in Celsius (from Fahrenheit): " + C + " ° ");
    }
}
