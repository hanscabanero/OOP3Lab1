package entities;

public class Dishwasher extends Appliance {
    // Constants for sound ratings
    public static final String SOUND_RATING_QUIETEST = "Qt";
    public static final String SOUND_RATING_QUIETER = "Qr";
    public static final String SOUND_RATING_QUIET = "Qu";
    public static final String SOUND_RATING_MODERATE = "M";

    private String feature;
    private String soundRating;

    public String getFeature() {
        return feature;
    }

    public String getSoundRating() {
        return soundRating;
    }

    public String getSoundRatingDisplay() {
        switch (soundRating) {
            case SOUND_RATING_QUIETEST:
                return "Quietest";
            case SOUND_RATING_QUIETER:
                return "Quieter";
            case SOUND_RATING_QUIET:
                return "Quiet";
            case SOUND_RATING_MODERATE:
                return "Moderate";
            default:
                return "(Unknown)";
        }
    }

    public Dishwasher(long itemNumber, String brand, int quantity, double wattage, String color,
                      double price, String feature, String soundRating) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.feature = feature;
        this.soundRating = soundRating;
    }

    @Override
    public String formatForFile() {
        return super.formatForFile() + ";" + feature + ";" + soundRating;
    }

    @Override
    public String toString() {
        return "Item Number: " + getItemNumber() + "\n" +
               "Brand: " + getBrand() + "\n" +
               "Quantity: " + getQuantity() + "\n" +
               "Wattage: " + getWattage() + "\n" +
               "Color: " + getColor() + "\n" +
               "Price: " + getPrice() + "\n" +
               "Feature: " + feature + "\n" +
               "Sound Rating: " + getSoundRatingDisplay();
    }
}
