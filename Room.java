public class Room {
    private String roomNumber;
    private String availability; // Available or Unavailable
    private String status; // Status like Cleaned, Occupied, etc.
    private double price;
    private String bedType;
    private String occupiedTime;

    // Constructor
    public Room(String roomNumber, String availability, String status, double price, String bedType) {
        this.roomNumber = roomNumber;
        this.availability = availability;
        this.status = status;
        this.price = price;
        this.bedType = bedType;
    }

    // Getters and Setters
    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getBedType() {
        return bedType;
    }

    public void setBedType(String bedType) {
        this.bedType = bedType;
    }

    public String getOccupiedTime() {
        return occupiedTime;
    }

    public void setOccupiedTime(String occupiedTime) {
        this.occupiedTime = occupiedTime;
    }
}
