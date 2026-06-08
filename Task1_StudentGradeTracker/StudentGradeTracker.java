import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    // Constructor
    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== Student Grade Tracker =====");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Input student details
        for (int i = 1; i <= n; i++) {

            System.out.println("\nEnter details for Student " + i);

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter student grade: ");
            double grade = sc.nextDouble();
            sc.nextLine(); // consume newline

            students.add(new Student(name, grade));
        }

        // Variables for calculations
        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;

        // Process grades
        for (Student s : students) {

            total += s.grade;

            if (s.grade > highest) {
                highest = s.grade;
                highestStudent = s.name;
            }

            if (s.grade < lowest) {
                lowest = s.grade;
                lowestStudent = s.name;
            }
        }

        double average = total / students.size();

        // Display Summary Report
        System.out.println("\n===== SUMMARY REPORT =====");

        System.out.println("\nStudent Grades:");
        for (Student s : students) {
            System.out.println("Name: " + s.name + " | Grade: " + s.grade);
        }

        System.out.println("\nAverage Grade: " + average);

        System.out.println("Highest Grade: " + highest +
                " (Student: " + highestStudent + ")");

        System.out.println("Lowest Grade: " + lowest +
                " (Student: " + lowestStudent + ")");

        System.out.println("\n===== End of Report =====");

        sc.close();
    }
}