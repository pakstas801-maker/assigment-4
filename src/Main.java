import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        RegistrationSystem system = new RegistrationSystem();

        while (true) {
            System.out.println("=== Course Registration System ===");
            System.out.println("1. Register for a course");
            System.out.println("2. View all registrations");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (choice == 1) {

                System.out.print("Enter student name: ");
                String name = scanner.nextLine();

                System.out.print("Enter student ID: ");
                String id = scanner.nextLine();

                Student student = new Student(name, id);

                System.out.print("Enter course name: ");
                String courseName = scanner.nextLine();

                System.out.print("Enter day (e.g. Monday): ");
                String day = scanner.nextLine();

                System.out.print("Enter time (e.g. 10:00): ");
                String time = scanner.nextLine();

                Course course = new Course(courseName, day, time);

                system.register(student, course);

            } else if (choice == 2) {
                system.showRegistrations();

            } else if (choice == 3) {
                System.out.println("Goodbye!");
                break;

            } else {
                System.out.println("Invalid option.\n");
            }
        }

        scanner.close();
    }
}
