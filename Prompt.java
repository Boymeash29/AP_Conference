import java.util.Scanner;

public class Prompt {

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void main(String[] args) {

        boolean run = true;

        FileManager manager = new FileManager("names.csv");
        Scanner scanner = new Scanner(System.in);

        while (run) { 
            clearScreen();
            System.out.println("Choose an option");
            System.out.println("1. Add attendee");
            System.out.println("2. Fill tables");
            System.out.println("3. Exit application");
            System.out.print("Please enter your choice (1-3): ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) { 
                case 1: 
                    System.out.println("Please provide the first name."); 
                    String first = scanner.nextLine(); 

                    System.out.println("Please provide the last name."); 
                    String last = scanner.nextLine(); 

                    System.out.println("Please provide the company ID."); 
                    int comp = scanner.nextInt(); 
                    scanner.nextLine();

                    manager.addAttendee(last, first, comp, "names.csv"); 
                    
                    break; 

                case 2: 
                    System.out.println("Filling tables."); 
                    break; 

                case 3:
                    System.out.println("Ending program.");
                    run = !run;
                    break;

                default: 
                    System.out.println("Invalid choice. Please restart and select 1-3."); 
                    break; 
            } 
        }

        scanner.close();
    }
}
