package entities;

public class Refrigerator extends Appliance {
    private final int numberOfDoors;
    private final int height;
    private final int width;

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public Refrigerator(long itemNumber, String brand, int quantity, double wattage,
                        String color, double price, int numberOfDoors, int height, int width) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.numberOfDoors = numberOfDoors;
        this.height = height;
        this.width = width;
    }

    @Override
    public String formatForFile() {
        return super.formatForFile() + ";" + numberOfDoors + ";" + height + ";" + width;
    }

    @Override
    public String toString() {
        return "Item Number: " + getItemNumber() + "\n" +
               "Brand: " + getBrand() + "\n" +
               "Quantity: " + getQuantity() + "\n" +
               "Wattage: " + getWattage() + "\n" +
               "Color: " + getColor() + "\n" +
               "Price: " + getPrice() + "\n" +
               "Number of Doors: " + numberOfDoors + "\n" +
               "Height: " + height + "\n" +
               "Width: " + width;
    }
}
