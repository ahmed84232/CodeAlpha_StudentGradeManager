import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private ArrayList<Double> grades;

    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public double getAverage() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public double getHighest() {
        if (grades.isEmpty()) return 0.0;
        double highest = grades.getFirst();
        for (double grade : grades) {
            if (grade > highest) highest = grade;
        }
        return highest;
    }

    public double getLowest() {
        if (grades.isEmpty()) return 0.0;
        double lowest = grades.get(0);
        for (double grade : grades) {
            if (grade < lowest) lowest = grade;
        }
        return lowest;
    }

    public int getGradeCount() {
        return grades.size();
    }
}

public class StudentGradeManager {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Student Grade Management System");
        System.out.println("========================================\n");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGrade();
                    break;
                case 3:
                    viewAllStudents();
                    break;
                case 4:
                    viewSummaryReport();
                    break;
                case 5:
                    removeStudent();
                    break;
                case 6:
                    running = false;
                    System.out.println("\nThank you for using Student Grade Manager. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("----------------------------------------");
        System.out.println("MENU:");
        System.out.println("1. Add new student");
        System.out.println("2. Add grade to student");
        System.out.println("3. View all students");
        System.out.println("4. View summary report");
        System.out.println("5. Remove student");
        System.out.println("6. Exit");
        System.out.println("----------------------------------------");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        students.add(new Student(name));
        System.out.println("Student '" + name + "' added successfully!");
    }

    private static void addGrade() {
        if (students.isEmpty()) {
            System.out.println("No students available. Please add a student first.");
            return;
        }

        System.out.println("\nSelect a student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        int studentIndex = getIntInput("Enter student number: ") - 1;
        if (studentIndex < 0 || studentIndex >= students.size()) {
            System.out.println("Invalid student selection.");
            return;
        }

        double grade = getDoubleInput("Enter grade (0-100): ");
        if (grade < 0 || grade > 100) {
            System.out.println("Grade must be between 0 and 100.");
            return;
        }

        students.get(studentIndex).addGrade(grade);
        System.out.println("Grade added successfully!");
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n=== All Students ===");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%d. %s - Grades: %d | Avg: %.2f | High: %.2f | Low: %.2f%n",
                    i + 1, s.getName(), s.getGradeCount(), s.getAverage(), s.getHighest(), s.getLowest());
        }
    }

    private static void viewSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("         SUMMARY REPORT");
        System.out.println("========================================");
        System.out.printf("%-20s %-10s %-10s %-10s %-10s%n", "Name", "Count", "Average", "Highest", "Lowest");
        System.out.println("--------------------------------------------------------");

        double overallSum = 0;
        int overallCount = 0;

        for (Student s : students) {
            System.out.printf("%-20s %-10d %-10.2f %-10.2f %-10.2f%n",
                    s.getName(), s.getGradeCount(), s.getAverage(), s.getHighest(), s.getLowest());
            overallSum += s.getAverage() * s.getGradeCount();
            overallCount += s.getGradeCount();
        }

        System.out.println("--------------------------------------------------------");
        double overallAverage = overallCount > 0 ? overallSum / overallCount : 0;
        System.out.printf("%-20s %-10d %-10.2f%n", "OVERALL", overallCount, overallAverage);
        System.out.println("========================================");
    }

    private static void removeStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nSelect a student to remove:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }

        int studentIndex = getIntInput("Enter student number: ") - 1;
        if (studentIndex < 0 || studentIndex >= students.size()) {
            System.out.println("Invalid student selection.");
            return;
        }

        String removedName = students.get(studentIndex).getName();
        students.remove(studentIndex);
        System.out.println("Student '" + removedName + "' removed successfully!");
    }

    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
