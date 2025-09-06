import java.util.Scanner;
class Student {
    String name;
    int id;
    float grade1, grade2, grade3;

    float calculateAverage() {
        return (grade1 + grade2 + grade3) / 3;
    }

    boolean isPassed() {
        return calculateAverage() >= 50;
    }

    void displayInfo() {
        float avg = calculateAverage();
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Grades: " + grade1 + ", " + grade2 + ", " + grade3);
        System.out.println("Average: " + avg);
        if (isPassed()) {
            System.out.println("Result: Passed ✅");
        } else {
            System.out.println("Result: Failed ❌");
        }
        System.out.println("----------------------------");
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array to store 3 students
        Student[] students = new Student[3];

        // Loop to input student info
        for (int i = 0; i < students.length; i++) {
            students[i] = new Student();

            System.out.println("Enter details for Student " + (i + 1));

            System.out.print("Enter ID: ");
            students[i].id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter Name: ");
            students[i].name = sc.nextLine();

            System.out.print("Enter Grade 1: ");
            students[i].grade1 = sc.nextFloat();

            System.out.print("Enter Grade 2: ");
            students[i].grade2 = sc.nextFloat();

            System.out.print("Enter Grade 3: ");
            students[i].grade3 = sc.nextFloat();

            System.out.println();
        }

        // Display results
        System.out.println("===== Student Results =====");
        for (Student s : students) {
            s.displayInfo();
        }

        sc.close();
    }
}
