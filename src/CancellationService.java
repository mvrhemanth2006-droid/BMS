public class CancellationService {

    public void cancelBooking(Reservation reservation, BookingHistory history) {

        if (history.getBookings().remove(reservation)) {
            System.out.println("Booking cancelled for " + reservation.getGuestName());
        } else {
            System.out.println("Booking not found for cancellation");
        }
    }
}