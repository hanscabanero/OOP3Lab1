import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        ModernAppliances app = new MyModernAppliances();
        Scanner scanner = new Scanner(System.in);
        ModernAppliances.Options option = ModernAppliances.Options.None;

        while (option != ModernAppliances.Options.SaveExit) {
            app.displayMenu();
            int input = Integer.parseInt(scanner.nextLine());

            option = ModernAppliances.Options.values()[input];

            switch (option) {
                case Checkout -> app.checkout();
                case Find -> app.find();
                case DisplayType -> app.displayType();
                case RandomList -> app.randomList();
                case SaveExit -> app.save();
                default -> System.out.println("Invalid option entered. Please try again.");
            }
        }
    }
}