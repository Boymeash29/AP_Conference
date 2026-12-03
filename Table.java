// Made up of a collection of Attendees
// May be considered superfluous but good practice
// a table of attendee objects 
// getters and setters?  Constructor?  Parameters?
// Does it matter if you load information first?  then seat?

public class Table {

    private int tableNum;

    public Table () {

    }

    public void placeAttendee () {

    }
    
    public int getTable () {
        return tableNum;
    }

    public String toString () {
        return "Table id=" + tableNum;
    }
}