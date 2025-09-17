package entities;

public class Vacuum extends Appliance {
    private final String grade;
    private final short batteryVoltage;

    public String getGrade() {
        return grade;
    }

    public short getBatteryVoltage() {
        return batteryVoltage;
    }

    public Vacuum(long itemNumber, String brand, int quantity, double wattage, String color,
                  double price, String grade, short batteryVoltage) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.grade = grade;
        this.batteryVoltage = batteryVoltage;
    }

    @Override
    public String formatForFile() {
        return super.formatForFile() + ";" + grade + ";" + batteryVoltage;
    }

    @Override
    public String toString() {
        return "Item Number: " + getItemNumber() + "\n" +
               "Brand: " + getBrand() + "\n" +
               "Quantity: " + getQuantity() + "\n" +
               "Wattage: " + getWattage() + "\n" +
               "Color: " + getColor() + "\n" +
               "Price: " + getPrice() + "\n" +
               "Grade: " + grade + "\n" +
               "Battery Voltage: " + batteryVoltage;
    }
}
