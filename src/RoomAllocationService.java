public class RoomAllocationService {

    public void allocateRoom(Reservation request, RoomInventory inventory, BookingHistory history) {

        for (Room room : inventory.getRooms()) {

            if (room.isAvailable() &&
                    room.getType().equalsIgnoreCase(request.getRoomType())) {

                room.bookRoom();
                history.addBooking(request);

                System.out.println("Room allocated to " + request.getGuestName()
                        + " (Room Type: " + request.getRoomType() + ")");
                return;
            }
        }

        System.out.println("No " + request.getRoomType()
                + " rooms available for " + request.getGuestName());
    }
}