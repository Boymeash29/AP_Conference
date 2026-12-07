public class Seat {

    private int amountTable;
    private int seatQuant;
    private Table[] tables;

    public Seat (int tableAmount) {
        Table[] tables = new Table[tableAmount];
    }

    public void createTables (int quantSeat) {
        for (int i = 0; i < amountTable; i++) {
            tables[i] = new Table(i+1, seatQuant);
        }
    }

    public void fillTables () {
        placeAttendee();
    }

}