public class RoomSearchService {

    public void searchAvailableRooms(String type, RoomInventory inventory) {

        System.out.println("\nAvailable " + type + " Rooms:");

        boolean found = false;

        for (Room room : inventory.getRooms()) {
            if (room.isAvailable() &&
                    room.getType().equalsIgnoreCase(type)) {

                System.out.println("Room No: " + room.getRoomNumber());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available");
        }
    }
}