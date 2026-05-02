import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Rooms {
    private List<Room> rooms;

    public Rooms() {
        rooms = new ArrayList<>();
        generateRandomRooms();
    }

    // Add a room to the list
    public void addRoom(Room room) {
        rooms.add(room);
    }

    // Delete a room from the list by its room number
    public void deleteRoom(String roomNumber) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null) {
            rooms.remove(room);
        }
    }

    // Generate random rooms for initialization
    private void generateRandomRooms() {
        Random random = new Random();
        for (int i = 1; i <= 30; i++) {
            String roomNumber = String.valueOf(100 + i);
            String availability = "Available";
            String status = "Cleaned";
            double price = 1000 + random.nextInt(5000);
            String bedType = random.nextBoolean() ? "Single Bed" : "Double Bed";
            boolean feature = random.nextBoolean();

            Room room;
            if (bedType.equals("Single Bed")) {
                room = new SingleBed(roomNumber, availability, status, price, bedType, feature);
            } else {
                room = new DoubleBed(roomNumber, availability, status, price, bedType, feature);
            }
            rooms.add(room);
        }
    }

    // Return the list of all rooms
    public List<Room> getRooms() {
        return rooms;
    }

    // Retrieve a room by its room number
    public Room getRoomByNumber(String roomNumber) {
        for (Room room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }

    // Update the status, availability, and occupied time for a room
    public void updateRoomStatus(String roomNumber, String status, String checkInTime) {
        Room room = getRoomByNumber(roomNumber);
        if (room != null) {
            room.setStatus(status);
            room.setAvailability("Unavailable");
            room.setOccupiedTime(checkInTime);
        }
    }

    // Return an array of room numbers that are currently available
    public String[] getAvailableRoomNumbers() {
        List<String> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if ("Available".equalsIgnoreCase(room.getAvailability())) {
                availableRooms.add(room.getRoomNumber());
            }
        }
        return availableRooms.toArray(new String[0]);
    }
}
