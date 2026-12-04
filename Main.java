
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Generator generator = new Generator("E01", "Ultra Generator", "Generator", "500", "Available");
        WaterPump waterpump = new WaterPump("E02", "Ultra Pump", "Pump", "300", "Available");
        LawnMower lawnmower = new LawnMower("E03", "Ultra Mower", "Mower", "250", "Available");
        Mouse mouse = new Mouse("E04", "Ultra Mouse", "Mouse", "50", "Available");
        KeyBoard keyboard = new KeyBoard("E05", "Ultra Keyboard", "Keyboard", "75", "Available");

        Equipment[] equipment = {
            generator, waterpump, lawnmower, mouse, keyboard
        };

        int choice;

        do {
            System.out.println("\n===== EQUIPMENT RENTAL SYSTEM =====");
            System.out.println("[1] View Equipment");
            System.out.println("[2] Rent Equipment");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n===== EQUIPMENT LIST =====");

                    for (Equipment item : equipment) {
                        item.displayInfo();
                    }
                    break;

                case 2:
                    System.out.println("\nRent Equipment");
                    System.out.print("Enter Equipment ID: ");
                    String id = input.next();

                    boolean found = false;

                    for (Equipment item : equipment) {
                        if (item.getId().equalsIgnoreCase(id)) {
                            found = true;
                            System.out.println("Equipment found!");
                            item.displayInfo();
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Equipment ID not found.");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
