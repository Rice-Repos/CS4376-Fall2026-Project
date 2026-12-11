import java.time.LocalDate;

public class Reserve {
    private final int reserveID;
    private final int userID;
    private final int itemID;
    private final LocalDate reservationDate;

    public Reserve(int reserveID, int userID, int itemID) {
        this.reserveID = reserveID;
        this.userID = userID;
        this.itemID = itemID;
        this.reservationDate = LocalDate.now();
    }

    public int getUserID() { return userID; }
    public int getItemID() { return itemID; }
}
