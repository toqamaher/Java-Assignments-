import java.util.ArrayList;
import java.util.Scanner;

public class BusinessSystem {

    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        int choice;
        do {
            System.out.println("\n===== Business System Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Total Payroll");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Choose Employee Type:");
                    System.out.println("1. Manager");
                    System.out.println("2. SalesPerson");
                    System.out.println("3. Intern");
                    int type = sc.nextInt();

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Base Salary: ");
                    double baseSalary = sc.nextDouble();

                    if (type == 1) {
                        System.out.print("Enter Bonus: ");
                        double bonus = sc.nextDouble();
                        employees.add(new Manager(id, name, baseSalary, bonus));
                    } else if (type == 2) {
                        System.out.print("Enter Commission: ");
                        double commission = sc.nextDouble();
                        employees.add(new SalesPerson(id, name, baseSalary, commission));
                    } else if (type == 3) {
                        employees.add(new Intern(id, name, baseSalary));
                    } else {
                        System.out.println("Invalid Employee Type!");
                    }
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employees added yet.");
                    } else {
                        System.out.println("\n--- Employee List ---");
                        for (Employee emp : employees) {
                            emp.displayInfo();
                            System.out.println("Total Salary: " + emp.calculateSalary());
                            System.out.println("-----------------------------");
                        }
                    }
                    break;

                case 3:
                    double totalPayroll = 0;
                    for (Employee emp : employees) {
                        totalPayroll += emp.calculateSalary();
                    }
                    System.out.println("Total Payroll = " + totalPayroll);
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 4);

        sc.close();
    }
}
