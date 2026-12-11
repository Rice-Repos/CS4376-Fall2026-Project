import java.time.LocalDate;

public class Checkout {
    private final int checkoutID;
    private final int itemID;
    private final int userID;
    private final LocalDate date;
    private LocalDate returnDate; // null until the item is returned

    public Checkout(int checkoutID, int itemID, int userID) {
        this.checkoutID = checkoutID;
        this.itemID = itemID;
        this.userID = userID;
        this.date = LocalDate.now();
    }

    public int getItemID() { return itemID; }
    public int getUserID() { return userID; }
    public boolean isReturned() { return returnDate != null; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
}
