public class SingleBed extends Room {
    private boolean loungeChair;

    public SingleBed(String roomNumber, String availability, String status, double price, String bedType, boolean loungeChair) {
        super(roomNumber, availability, status, price, bedType);
        this.loungeChair = loungeChair;
    }

    public boolean getLoungeChair() { return loungeChair; }
    public void setLoungeChair(boolean loungeChair) { this.loungeChair = loungeChair; }
}