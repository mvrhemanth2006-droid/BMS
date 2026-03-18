import java.util.ArrayList;
import java.util.List;

public class BookingHistory {
    private List<Reservation> bookings = new ArrayList<>();

    public void addBooking(Reservation reservation) {
        bookings.add(reservation);
    }

    public List<Reservation> getBookings() {
        return bookings;
    }
}