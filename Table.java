// Made up of a collection of Attendees
// May be considered superfluous but good practice
// a table of attendee objects 
// getters and setters?  Constructor?  Parameters?
// Does it matter if you load information first?  then seat?

public class Table {

    private int tableNum;
    private Attendee[] attendees;
    private boolean place;

    public Table (int num, int initSize) {
        num = tableNum;
        Attendee[] attendees = new Attendee[initSize];
    }

    public void placeAttendee (String name, int pos) {
        attendees[pos] = new Attendee name;
    }

    public boolean canPlace (Attendee name) {
        if (attendees[0].getCompany() == attendees[1].getCompany()) {
            place = false;
        }
        return place;
    }
    
    public int getTable () {
        return tableNum;
    }

    public String toString () {
        return "Table id=" + tableNum;
    }
}