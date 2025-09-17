package entities;

public class Microwave extends Appliance {
    // Constants
    public static final char ROOM_TYPE_KITCHEN = 'K';
    public static final char ROOM_TYPE_WORK_SITE = 'W';

    private final float capacity;
    private final char roomType;

    public float getCapacity() {
        return capacity;
    }

    public char getRoomType() {
        return roomType;
    }

    public String getRoomTypeDisplay() {
        switch (roomType) {
            case ROOM_TYPE_KITCHEN:
                return "Kitchen";
            case ROOM_TYPE_WORK_SITE:
                return "Work Site";
            default:
                return "(Unknown)";
        }
    }

    public Microwave(long itemNumber, String brand, int quantity, double wattage, String color,
                     double price, float capacity, char roomType) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.capacity = capacity;
        this.roomType = roomType;
    }

    @Override
    public String formatForFile() {
        return super.formatForFile() + ";" + capacity + ";" + roomType;
    }

    @Override
    public String toString() {
        return "Item Number: " + getItemNumber() + "\n" +
               "Brand: " + getBrand() + "\n" +
               "Quantity: " + getQuantity() + "\n" +
               "Wattage: " + getWattage() + "\n" +
               "Color: " + getColor() + "\n" +
               "Price: " + getPrice() + "\n" +
               "Capacity: " + capacity + "\n" +
               "Room Type: " + getRoomTypeDisplay();
    }
}
