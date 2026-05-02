public class DoubleBed extends Room {
    private boolean balcony;

    public DoubleBed(String roomNumber, String availability, String status, double price, String bedType, boolean balcony) {
        super(roomNumber, availability, status, price, bedType);
        this.balcony = balcony;
    }

    public boolean getBalcony() { return balcony; }
    public void setBalcony(boolean balcony) { this.balcony = balcony; }
}