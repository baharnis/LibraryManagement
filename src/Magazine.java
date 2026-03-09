public class Magazine extends Material implements Borrowable {
    private boolean isBorrowed;
    private int remainingDays;

    public Magazine(String id, String title, int year) {
        super(id, title, year);
        this.isBorrowed = false;
        this.remainingDays = 0;
    }

    @Override
    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            remainingDays = 14;
            System.out.println(getTitle() + " has been borrowed. You have 14 days to return it.");
        } else {
            System.out.println(getTitle() + " is already borrowed (" + remainingDays + " days left).");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            remainingDays = 0;
            System.out.println(getTitle() + " has been returned.");
        } else {
            System.out.println(getTitle() + " was not borrowed.");
        }
    }

    @Override
    public boolean isAvailableToBorrow() {
        return !isBorrowed;
    }

    @Override
    public int getRemainingDays() {
        return remainingDays;
    }

    @Override
    public String toString() {
        return "Magazine, ID: " + getId() + " , Title: " + getTitle() +
                " , Year: " + getYear() + " , Status: " +
                (isBorrowed ? "borrowed (" + remainingDays + " days left)" : "available");
    }

    @Override
    public String toFileFormat() {
        return "MAGAZINE," + getId() + "," + getTitle() + "," + getYear() + "," + isBorrowed + "," + remainingDays;
    }
}


