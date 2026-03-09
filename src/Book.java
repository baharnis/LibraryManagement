public class Book extends Material implements Borrowable, Reservable {
    private String author;
    private boolean isBorrowed;
    private boolean isReserved;
    private String reservationHolder;
    private int remainingDays;

    public Book(String id, String title, String author, int year) {
        super(id, title, year);
        this.author = author;
        this.isBorrowed = false;
        this.isReserved = false;
        this.reservationHolder = null;
        this.remainingDays = 0;
    }

    public void setRemainingDays(int days) { this.remainingDays = days; }

    public void loadState(boolean borrowed, boolean reserved, String holder, int days) {
        this.isBorrowed = borrowed;
        this.isReserved = reserved;
        this.reservationHolder = holder;
        this.remainingDays = days;
    }

    @Override
    public void borrow() {
        if (!isBorrowed && !isReserved) {
            isBorrowed = true;
            remainingDays = 14;
            System.out.println(getTitle() + " has been borrowed. You have 14 days to return it.");
        } else if (isBorrowed) {
            System.out.println(getTitle() + " is already borrowed (" + remainingDays + " days left).");
        } else {
            System.out.println(getTitle() + " is not available to borrow.");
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
    public boolean isAvailableToBorrow() { return !isBorrowed && !isReserved; }
    @Override
    public int getRemainingDays() { return remainingDays; }

    @Override
    public void reserve(String user) {
        if (!isReserved) {
            isReserved = true;
            reservationHolder = user;
            System.out.println(getTitle() + " has been reserved by " + user + ".");
        } else {
            System.out.println(getTitle() + " is already reserved by " + reservationHolder + ".");
        }
    }

    @Override
    public void cancelReservation() {
        if (isReserved) {
            isReserved = false;
            reservationHolder = null;
            System.out.println(getTitle() + " reservation has been canceled.");
        }
    }

    @Override
    public boolean isReserved() { return isReserved; }
    @Override
    public String getReservationHolder() { return reservationHolder; }

    @Override
    public String toString() {
        String status = isBorrowed ? "borrowed (" + remainingDays + " days left)"
                : isReserved ? "reserved by " + reservationHolder
                : "available";
        return "Book, ID: " + getId() + ", Title: " + getTitle() +
                ", Author: " + author + ", Year: " + getYear() +
                ", Status: " + status;
    }

    @Override
    public String toFileFormat() {
        return "BOOK," + getId() + "," + getTitle() + "," + author + "," + getYear() + "," +
                isBorrowed + "," + isReserved + "," +
                (reservationHolder == null ? "" : reservationHolder) + "," + remainingDays;
    }
}
