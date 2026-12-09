import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        StudentService service = new StudentService();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = readInteger();

            switch (choice) {

                case 1:

                    System.out.println("\n--- Add Student ---");

                    String name = readName();

                    int age = readPositiveNumber("Enter Age: ");

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    String email = readEmail();

                    Student student = new Student(
                            0, name, age, department, email
                    );

                    service.addStudent(student);

                    break;

                case 2:

                    System.out.println("\n--- All Students ---");

                    service.viewStudents();

                    break;

                case 3:

                    System.out.println("\n--- Search Student ---");

                    int searchId = readPositiveNumber("Enter Student ID: ");

                    service.searchStudent(searchId);

                    break;

                case 4:

                    System.out.println("\n--- Update Student ---");

                    int updateId = readPositiveNumber("Enter Student ID: ");

                    String newName = readName();

                    int newAge = readPositiveNumber("Enter New Age: ");

                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();

                    String newEmail = readEmail();

                    service.updateStudent(
                            updateId,
                            newName,
                            newAge,
                            newDepartment,
                            newEmail
                    );

                    break;

                case 5:

                    System.out.println("\n--- Delete Student ---");

                    int deleteId = readPositiveNumber("Enter Student ID: ");

                    service.deleteStudent(deleteId);

                    break;

                case 6:

                    System.out.println("Thank you for using Student Management System!");

                    break;

                default:

                    System.out.println("Invalid choice! Please select 1 to 6.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Read Integer
    public static int readInteger() {

        while (true) {

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                System.out.print("Enter again: ");
            }
        }
    }

    // Positive Number Validation
    public static int readPositiveNumber(String message) {

        while (true) {

            System.out.print(message);

            int number = readInteger();

            if (number > 0) {
                return number;
            }

            System.out.println("Invalid number! Please enter a positive number.");
        }
    }

    // Name Validation
    public static String readName() {

        while (true) {

            System.out.print("Enter Name: ");

            String name = sc.nextLine().trim();

            if (name.matches("[a-zA-Z ]+") && !name.isBlank()) {
                return name;
            }

            System.out.println("Invalid name! Please enter letters only.");
        }
    }

    // Email Validation
    public static String readEmail() {

        while (true) {

            System.out.print("Enter Email: ");

            String email = sc.nextLine().trim();

            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                return email;
            }

            System.out.println("Invalid email! Please enter a valid email.");
        }
    }
}