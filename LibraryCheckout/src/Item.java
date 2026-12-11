public class Item {
    private final int itemID;
    private boolean available = true;
    private String title;

    public Item(int itemID, String title) {
        this.itemID = itemID;
        this.title=  title;
    }

    public int getItemID() { return itemID; }
    public boolean isAvailable() { return available; }
    public String getTitle() { return title; }
    public void setAvailable(boolean available) { this.available = available; }
}
