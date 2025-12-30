import java.util.Scanner;

class StudentGradeCalculator {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the number of grades: ");
        int numGrades = scan.nextInt();
        System.out.println("Enter the grades:");
        int sum = 0;
        for (int i = 0; i < numGrades; i++) {
            int grade = scan.nextInt();
            sum += grade;
        }
        double average = (double) sum / numGrades;
        System.out.printf("The average grade is: %.2f%n", average);
        scan.close();
    }
}
