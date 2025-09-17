import java.io.*;
import java.util.*;

public abstract class ModernAppliances {
    public static final String APPLIANCES_TEXT_FILE = "appliances.txt";

    public enum Options {
        None, Checkout, Find, DisplayType, RandomList, SaveExit
    }

    protected List<Appliance> appliances;

    public ModernAppliances() {
        this.appliances = readAppliances();
    }

    public List<Appliance> getAppliances() {
        return new ArrayList<>(appliances);
    }

    public void displayMenu() {
        System.out.println("Welcome to Modern Appliances!");
        System.out.println("How May We Assist You?");
        System.out.println("1 – Check out appliance");
        System.out.println("2 – Find appliances by brand");
        System.out.println("3 – Display appliances by type");
        System.out.println("4 – Produce random appliance list");
        System.out.println("5 – Save & exit");
    }

    public abstract void checkout();
    public abstract void find();
    public abstract void displayRefrigerators();
    public abstract void displayVacuums();
    public abstract void displayMicrowaves();
    public abstract void displayDishwashers();
    public abstract void randomList();

    public void displayType() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Appliance Types");
        System.out.println("1 – Refrigerators");
        System.out.println("2 – Vacuums");
        System.out.println("3 – Microwaves");
        System.out.println("4 – Dishwashers");
        System.out.print("Enter type of appliance: ");

        int type = scanner.nextInt();
        switch (type) {
            case 1 -> displayRefrigerators();
            case 2 -> displayVacuums();
            case 3 -> displayMicrowaves();
            case 4 -> displayDishwashers();
            default -> System.out.println("Invalid appliance type entered.");
        }
    }

    public void save() {
        System.out.print("Saving... ");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(APPLIANCES_TEXT_FILE))) {
            for (Appliance appliance : appliances) {
                writer.write(appliance.formatForFile());
                writer.newLine();
            }
            System.out.println("DONE!");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    private List<Appliance> readAppliances() {
        List<Appliance> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(APPLIANCES_TEXT_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Appliance appliance = createApplianceFromLine(line);
                if (appliance != null) list.add(appliance);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
        return list;
    }

    private Appliance createApplianceFromLine(String line) {
        // Implement parsing logic based on your Appliance subclasses
        return null;
    }

    public void displayAppliancesFromList(List<Appliance> list, int max) {
        if (list.isEmpty()) {
            System.out.println("No appliances found.");
            return;
        }

        System.out.println("Found appliances:");
        for (int i = 0; i < list.size() && (max == 0 || i < max); i++) {
            System.out.println(list.get(i));
        }
    }
}
