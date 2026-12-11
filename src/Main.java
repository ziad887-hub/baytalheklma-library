import java.util.Scanner;

/**
 * Bayt Al Hekma Library Management System.
 * The console entry point. It creates one Library and one Scanner
 * and handles staff input and success messages.
 */
public class Main {
    private final Library library = new Library();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        System.out.println("Welcome to Bayt Al Hekma Library Management System");
        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    registerMember();
                    break;
                case 3:
                    library.displayItems();
                    break;
                case 4:
                    library.displayMembers();
                    break;
                case 5:
                    borrowItem();
                    break;
                case 6:
                    returnItem();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Unknown option. Please choose 0-6.");
                    break;
            }
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("\nLibrary Menu:");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private String readNonBlank(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (!line.trim().isEmpty()) {
                return line.trim();
            }
            System.out.println("Input cannot be blank.");
        }
    }

    private void addItem() {
        System.out.println("Select item type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");
        int type = readInt("Enter type (1-3): ");

        if (type < 1 || type > 3) {
            System.out.println("Invalid type. Please enter 1, 2, or 3.");
            return;
        }

        int id = readInt("Enter catalogue ID (positive): ");
        if (id <= 0) {
            System.out.println("Error: Catalogue ID must be positive.");
            return;
        }

        String title = readNonBlank("Enter title: ");

        LibraryItem item = null;
        if (type == 1) {
            String author = readNonBlank("Enter author: ");
            item = new Book(id, title, author);
        } else if (type == 2) {
            int issue = readInt("Enter issue number (positive): ");
            if (issue <= 0) {
                System.out.println("Error: Issue number must be positive.");
                return;
            }
            item = new Magazine(id, title, issue);
        } else {
            int duration = readInt("Enter duration in minutes (positive): ");
            if (duration <= 0) {
                System.out.println("Error: Duration must be positive.");
                return;
            }
            item = new DVD(id, title, duration);
        }

        library.addItem(item);
    }

    private void registerMember() {
        System.out.println("Select member type:");
        System.out.println("1. Student");
        System.out.println("2. Teacher");
        int type = readInt("Enter type (1-2): ");

        if (type < 1 || type > 2) {
            System.out.println("Invalid type. Please enter 1 or 2.");
            return;
        }

        int id = readInt("Enter membership ID (positive): ");
        if (id <= 0) {
            System.out.println("Error: Membership ID must be positive.");
            return;
        }

        String name = readNonBlank("Enter name: ");

        Member member = null;
        if (type == 1) {
            int grade = readInt("Enter grade (1-12): ");
            if (grade < 1 || grade > 12) {
                System.out.println("Error: Grade must be between 1 and 12.");
                return;
            }
            member = new Student(id, name, grade);
        } else {
            String dept = readNonBlank("Enter department: ");
            member = new Teacher(id, name, dept);
        }

        library.registerMember(member);
    }

    private void borrowItem() {
        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");
        library.borrowItem(memberId, itemId);
    }

    private void returnItem() {
        int memberId = readInt("Enter member ID: ");
        int itemId = readInt("Enter item ID: ");
        int daysLate = readInt("Enter late days (whole number): ");
        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.printf("Fee: EGP %.2f%n", fee);
        }
    }
}