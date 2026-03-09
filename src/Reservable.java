public interface Reservable {
    void reserve(String user);
    void cancelReservation();
    boolean isReserved();
    String getReservationHolder();
}

