import java.util.Scanner;

public class Prompt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Add attendee");
        System.out.println("2. Fill tables");
        System.out.print("Please enter your choice (1-2): ");

        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Please provide the name.");
                break;
            case 2:
                System.out.println("Filling tables.");
                break;
            default:
                System.out.println("Invalid choice. Please restart and select 1-2.");
                break;
        }

        scanner.close();
    }
}
