import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UserController {
    private final List<Checkout> checkoutList = new ArrayList<>();
    private final List<Reserve> reserveList = new ArrayList<>();
    private int nextCheckoutID = 1;
    private int nextReserveID = 1;

    /** rentItem: succeeds only if the item is available and not reserved by someone else. */
    public boolean rentItem(User user, Item item) {
        if (!item.isAvailable()) {
            return false;
        }
        Reserve reservation = findReservation(item);
        if (reservation != null) {
            if (reservation.getUserID() != user.getUserID()) {
                return false;
            }
            reserveList.remove(reservation); // the reserver is claiming their reservation
        }
        item.setAvailable(false);
        checkoutList.add(new Checkout(nextCheckoutID++, item.getItemID(), user.getUserID()));
        return true;
    }

    /** returnItem: succeeds only if this user has the item checked out. */
    public boolean returnItem(User user, Item item) {
        for (Checkout c : checkoutList) {
            if (!c.isReturned()
                    && c.getItemID() == item.getItemID()
                    && c.getUserID() == user.getUserID()) {
                c.setReturnDate(LocalDate.now());
                item.setAvailable(true);
                return true;
            }
        }
        return false;
    }

    /** reserveItem: only while the item is checked out, and only one reservation per item. */
    public boolean reserveItem(User user, Item item) {
        if (item.isAvailable() || findReservation(item) != null) {
            return false;
        }
        reserveList.add(new Reserve(nextReserveID++, user.getUserID(), item.getItemID()));
        return true;
    }

    private Reserve findReservation(Item item) {
        for (Reserve r : reserveList) {
            if (r.getItemID() == item.getItemID()) {
                return r;
            }
        }
        return null;
    }
}
