// Base file from w3 schools

import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.util.Scanner;             // Import the Scanner class to read text files
import java.io.FileWriter;            // Import the FileWriter class
import java.io.IOException;           // Import the IOException class

public class FileManager {

    File file;
    private int count;
    public Attendee[] readFile(String fileName) {

        file = new File(fileName);
        Attendee[] attendees = new Attendee[0];

        try {
            // find amount of attendees (would be amazing use of an arraylist)
            count = 0;
            try (Scanner counter = new Scanner(file)) {
                while (counter.hasNextLine()) {
                    counter.nextLine();
                    count++;
                }
            }

            attendees = new Attendee[count];

            // fill array with attendees
            try (Scanner myReader = new Scanner(file)) {
                int i = 0;
                while (myReader.hasNextLine()) {
                    String data = myReader.nextLine();
                    String[] parts = data.split(",");
                    attendees[i] = new Attendee(parts[1], parts[2], Integer.parseInt(parts[3])); // FIXED
                    i++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

        return attendees;
    }

    public Attendee[] sortList (String fileName) {
        Attendee[] attendees = readFile(fileName);
        
        int n = attendees.length;
        boolean needSort;

        for (int i = 0; i < n - 1; i++) {
            needSort = false;
            for (int j = 0; j < n - i - 1; j++) {
                
                if (attendees[j].getCompany() > attendees[j + 1].getCompany()) {
                    
                    Attendee temp = attendees[j];
                    attendees[j] = attendees[j + 1];
                    attendees[j + 1] = temp;
                    needSort = true;
                }
            }
            // if no elements were swapped, the list is already sorted
            if (!needSort) {
                break;
            }
        }

        // overwrite the file with the newly sorted data
        try {
            FileWriter myWriter = new FileWriter(fileName); 
            for (int i = 0; i < attendees.length; i++) {
                myWriter.write(attendees[i].getLastName() + "," + attendees[i].getFirstName() + "," + attendees[i].getCompany() + "\n");
            }
            myWriter.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        return attendees;
    }

    public void addAttendee (String last, String first, int com, String fileName) {

        file = new File(fileName);

        try {
            FileWriter myWriter = new FileWriter(fileName, true); // boolean true means add to last line
            myWriter.write(count+1 + "," + last + "," + first + "," + com);
            myWriter.close();  // must close manually
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

    }

    public FileManager(String fileName) {
        
        readFile(fileName);
    }
    
}