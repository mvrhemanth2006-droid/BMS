public class BookingReportService {

    public void displayAllBookings(BookingHistory history) {
        System.out.println("\nBooking History:");

        for (Reservation r : history.getBookings()) {
            System.out.println("Guest: " + r.getGuestName()
                    + ", Room Type: " + r.getRoomType());
        }
    }

    public void generateSummary(BookingHistory history) {
        int single = 0, doubleRoom = 0, suite = 0;

        for (Reservation r : history.getBookings()) {
            if (r.getRoomType().equalsIgnoreCase("Single")) single++;
            else if (r.getRoomType().equalsIgnoreCase("Double")) doubleRoom++;
            else if (r.getRoomType().equalsIgnoreCase("Suite")) suite++;
        }

        System.out.println("\nBooking Summary:");
        System.out.println("Single Rooms Booked: " + single);
        System.out.println("Double Rooms Booked: " + doubleRoom);
        System.out.println("Suite Rooms Booked: " + suite);
    }
}