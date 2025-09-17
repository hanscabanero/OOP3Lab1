package entities;

/**
 * Abstract representation of an appliance
 */
public abstract class Appliance {

    /**
     * Types of appliances
     */
    public enum ApplianceTypes {
        Unknown,
        Refrigerator,
        Vacuum,
        Microwave,
        Dishwasher
    }

    private final long itemNumber;
    private final String brand;
    private int quantity;
    private final double wattage;
    private final String color;
    private final double price;

    public ApplianceTypes getType() {
        return determineApplianceTypeFromItemNumber(itemNumber);
    }

    /**
     * Item number
     */
    public long getItemNumber() {
        return itemNumber;
    }

    /**
     * Brand of appliance
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Number of appliances
     */
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Wattage for appliance
     */
    public double getWattage() {
        return wattage;
    }

    /**
     * Color of appliance
     */
    public String getColor() {
        return color;
    }

    /**
     * Price for appliance
     */
    public double getPrice() {
        return price;
    }

    /**
     * Is there appliance(s) available
     */
    public boolean isAvailable() {
        return quantity > 0;
    }

    /**
     * Constructor for appliance
     *
     * @param itemNumber Item number
     * @param brand      Brand
     * @param quantity   Quantity
     * @param wattage    Wattage
     * @param color      Color
     * @param price      Price
     */
    protected Appliance(long itemNumber, String brand, int quantity, double wattage, String color, double price) {
        this.itemNumber = itemNumber;
        this.brand = brand;
        this.quantity = quantity;
        this.wattage = wattage;
        this.color = color;
        this.price = price;
    }

    /**
     * Checkout appliance
     */
    public void checkout() {
        this.quantity -= 1;
    }

    /**
     * Formats appliance to be stored in file
     *
     * @return Formatted string
     */
    public String formatForFile() {
        return String.join(";", String.valueOf(itemNumber), brand, String.valueOf(quantity),
                String.valueOf(wattage), color, String.valueOf(price));
    }

    /**
     * Determines appliance type from item number
     *
     * @param itemNumber Item number
     * @return Appliance type
     */
    public static ApplianceTypes determineApplianceTypeFromItemNumber(long itemNumber) {
        String firstDigitStr = String.valueOf(itemNumber).substring(0, 1);
        int firstDigit = Integer.parseInt(firstDigitStr);

        switch (firstDigit) {
            case 1:
                return ApplianceTypes.Refrigerator;
            case 2:
                return ApplianceTypes.Vacuum;
            case 3:
                return ApplianceTypes.Microwave;
            case 4:
            case 5:
                return ApplianceTypes.Dishwasher;
            default:
                return ApplianceTypes.Unknown;
        }
    }
}
