public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingHistory history = new BookingHistory();
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        RoomAllocationService allocationService = new RoomAllocationService();
        BookingReportService reportService = new BookingReportService();

        // Add rooms
        inventory.addRoom(new SingleRoom(101));
        inventory.addRoom(new SingleRoom(102));

        inventory.addRoom(new DoubleRoom(201));
        inventory.addRoom(new DoubleRoom(202));

        // 🔥 IMPORTANT FIX (Suite rooms add cheyyali)
        inventory.addRoom(new SuiteRoom(301));
        inventory.addRoom(new SuiteRoom(302));

        // Add booking requests
        Reservation r1 = new Reservation("Abhi", "Single");
        Reservation r2 = new Reservation("Subha", "Double");
        Reservation r3 = new Reservation("Vanmathi", "Suite");

        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Process bookings
        while (bookingQueue.hasPendingRequests()) {
            Reservation request = bookingQueue.getNextRequest();
            allocationService.allocateRoom(request, inventory, history);
        }

        // Display results
        reportService.displayAllBookings(history);
        reportService.generateSummary(history);
    }
}