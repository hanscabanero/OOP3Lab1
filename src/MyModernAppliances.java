import java.util.*;

import entities.Appliance;
import entities.Dishwasher;
import entities.Microwave;
import entities.Vacuum;
import entities.Refrigerator;

public class MyModernAppliances extends ModernAppliances {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void checkout() {
        System.out.print("Enter item number of an appliance: ");
        long itemNumber = Long.parseLong(scanner.nextLine());
        Appliance found = null;

        for (Appliance appliance : appliances) {
            if (appliance.getItemNumber() == itemNumber) {
                found = appliance;
                if (appliance.getQuantity() == 0) {
                    System.out.println("The appliance is not available to be checked out.");
                } else {
                    appliance.setQuantity(appliance.getQuantity() - 1);
                    System.out.println("Appliance '" + appliance.getItemNumber() + "' has been checked out.");
                    displayAppliancesFromList(List.of(appliance), 0);
                }
                break;
            }
        }

        if (found == null) {
            System.out.println("No appliances found with that item number.");
        }
    }

    @Override
    public void find() {
        System.out.print("Enter brand to search for: ");
        String brand = scanner.nextLine();
        List<Appliance> found = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance.getBrand().equalsIgnoreCase(brand)) {
                found.add(appliance);
            }
        }

        displayAppliancesFromList(found, 0);
    }

    @Override
    public void displayRefrigerators() {
        System.out.print("Enter number of doors: ");
        int doors = Integer.parseInt(scanner.nextLine());
        List<Appliance> found = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance instanceof Refrigerator) {
                Refrigerator fridge = (Refrigerator) appliance;
                if (fridge.getNumberOfDoors() == doors) {
                    found.add(fridge);
                }
            }
        }

        displayAppliancesFromList(found, 0);
    }

    @Override
    public void displayVacuums() {
        System.out.print("Enter battery voltage value: ");
        int voltage = Integer.parseInt(scanner.nextLine());
        List<Appliance> found = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance instanceof Vacuum) {
                Vacuum vacuum = (Vacuum) appliance;
                if (vacuum.getBatteryVoltage() == voltage) {
                    found.add(vacuum);
                }
            }
        }

        displayAppliancesFromList(found, 0);
    }

    @Override
    public void displayMicrowaves() {
        System.out.print("Enter room type (K or W): ");
        String roomTypeInput = scanner.nextLine().toUpperCase();
        if (roomTypeInput.isEmpty()) return;

        char roomType = roomTypeInput.charAt(0);
        List<Appliance> found = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance instanceof Microwave) {
                Microwave microwave = (Microwave) appliance;
                if (microwave.getRoomType() == roomType) {
                    found.add(microwave);
                }
            }
        }

        displayAppliancesFromList(found, 0);
    }

    @Override
    public void displayDishwashers() {
        System.out.print("Enter sound rating (Qt, Qr, Qu, M): ");
        String soundRating = scanner.nextLine();
        List<Appliance> found = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance instanceof Dishwasher) {
                Dishwasher dishwasher = (Dishwasher) appliance;
                if (dishwasher.getSoundRating().equalsIgnoreCase(soundRating)) {
                    found.add(dishwasher);
                }
            }
        }

        displayAppliancesFromList(found, 0);
    }

    @Override
    public void randomList() {
        System.out.print("Enter number of appliances: ");
        int count = Integer.parseInt(scanner.nextLine());
        List<Appliance> shuffled = new ArrayList<>(appliances);
        Collections.shuffle(shuffled);

        List<Appliance> selected = shuffled.subList(0, Math.min(count, shuffled.size()));
        System.out.println("Random appliances:");
        displayAppliancesFromList(selected, 0);
    }
}
