import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> grades = new ArrayList<>();

        System.out.println("Student Grade Tracker");
        System.out.println("Enter grades (enter -1 to finish):");

        double grade;
        while (true) {
            System.out.print("Enter grade: ");
            grade = scanner.nextDouble();
            if (grade == -1) {
                break;
            }
            if (grade >= 0 && grade <= 100) {
                grades.add(grade);
            } else {
                System.out.println("Invalid grade. Please enter a grade between 0 and 100.");
            }
        }

        if (grades.isEmpty()) {
            System.out.println("No grades entered.");
            scanner.close();
            return;
        }

        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        double average = sum / grades.size();

        double highest = Collections.max(grades);
        double lowest = Collections.min(grades);

        System.out.println("\n--- Summary Report ---");
        System.out.println("Total grades entered: " + grades.size());
        System.out.printf("Average score: %.2f\n", average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);

        scanner.close();
    }
}