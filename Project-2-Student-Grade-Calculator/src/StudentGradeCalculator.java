import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int subjects;
        int totalMarks = 0;
        double averagePercentage;
        char grade;

        System.out.println("STUDENT GRADE CALCULATOR");

        System.out.print("Enter number of subjects: ");
        subjects = sc.nextInt();

        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter marks obtained in Subject " + i + ": ");
            int marks = sc.nextInt();
            totalMarks += marks;
        }

        averagePercentage = (double) totalMarks / subjects;

        if (averagePercentage >= 90) {
            grade = 'A';
        }
        else if (averagePercentage >= 80) {
            grade = 'B';
        }
        else if (averagePercentage >= 70) {
            grade = 'C';
        }
        else if (averagePercentage >= 60) {
            grade = 'D';
        }
        else {
            grade = 'F';
        }

        System.out.println("\n RESULT ");
        System.out.println("Total Marks: " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}