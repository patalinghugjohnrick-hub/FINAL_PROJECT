
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Equipment[] equipment = {

            new Generator("E01", "Ultra Generator", "Generator", 500),
            new WaterPump("E02", "Ultra Pump", "Pump", 300),
            new LawnMower("E03", "Ultra Mower", "Mower", 250),
            new Mouse("E04", "Ultra Mouse", "Mouse", 50),
            new KeyBoard("E05", "Ultra Keyboard", "Keyboard", 75)

        };

        int choice = -1;

        do {

            System.out.println("\n===== EQUIPMENT RENTAL SYSTEM =====");
            System.out.println("[1] View Equipment");
            System.out.println("[2] Rent Equipment");
            System.out.println("[3] Return Equipment");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                input.next();
                continue;
            }

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nEquipment List:");

                    System.out.printf("%-8s %-20s %-15s %-17s %-12s%n",
                            "ID", "NAME", "TYPE", "DAILY RATE", "STATUS");

                    for (Equipment item : equipment) {
                        item.displayInfo();
                    }

                    break;

                case 2:

                    System.out.print("Enter Equipment ID: ");
                    String id = input.next();

                    Equipment selected = null;

                    for (Equipment item : equipment) {

                        if (item.getId().equalsIgnoreCase(id)) {
                            selected = item;
                            break;
                        }

                    }

                    if (selected == null) {
                        System.out.println("Equipment ID not found.");
                        break;
                    }

                    if (selected.getStatus().equalsIgnoreCase("Rented")) {
                        System.out.println("Equipment is already rented.");
                        break;
                    }

                    System.out.print("Enter number of days: ");

                    if (!input.hasNextInt()) {
                        System.out.println("Invalid number of days.");
                        input.next();
                        break;
                    }

                    int days = input.nextInt();

                    if (days < 1) {
                        System.out.println("Rental days must be at least 1.");
                        break;
                    }

                    double total = selected.calculateFee(days);

                    double baseFee = selected.getDailyRate() * days;
                    double extraCharge = total - baseFee;

                    Rentable rentable = selected;

                    if (rentable.rent(days)) {

                        System.out.println("\n===== RENTAL DETAILS =====");
                        System.out.println("Equipment: " + selected.getName());
                        System.out.println("Equipment ID: " + selected.getId());
                        System.out.println("Rental Days: " + days);

                        System.out.printf("Daily Rate: PHP %.2f%n",
                                selected.getDailyRate());

                        System.out.printf("Base Fee: PHP %.2f%n",
                                baseFee);

                        System.out.printf("Extra Charge: PHP %.2f%n",
                                extraCharge);

                        System.out.printf("TOTAL: PHP %.2f%n", total);

                        System.out.println("\n" + selected.getId()
                                + " is now Rented.");

                    } else {

                        System.out.println("Unable to rent equipment.");

                    }

                    break;

                case 3:

                    System.out.print("Enter Equipment ID to return: ");
                    String returnId = input.next();

                    Equipment returnItem = null;

                    for (Equipment item : equipment) {

                        if (item.getId().equalsIgnoreCase(returnId)) {
                            returnItem = item;
                            break;
                        }

                    }

                    if (returnItem == null) {
                        System.out.println("Equipment ID not found.");
                        break;
                    }

                    if (returnItem.getStatus().equalsIgnoreCase("Available")) {
                        System.out.println("Equipment is not currently rented.");
                        break;
                    }

                    try {
                        Class<?> type = returnItem.getClass();
                        java.lang.reflect.Field statusField = null;

                        while (type != null) {
                            try {
                                statusField = type.getDeclaredField("status");
                                break;
                            } catch (NoSuchFieldException ignored) {
                                type = type.getSuperclass();
                            }
                        }

                        if (statusField == null) {
                            throw new NoSuchFieldException("status");
                        }

                        statusField.setAccessible(true);
                        statusField.set(returnItem, "Available");

                    } catch (ReflectiveOperationException e) {
                        System.out.println("Unable to update equipment status.");
                        break;
                    }

                    System.out.println("\nEquipment Successfully Returned!");
                    System.out.println("Equipment: " + returnItem.getName());
                    System.out.println("Equipment ID: " + returnItem.getId());
                    System.out.println("Status: " + returnItem.getStatus());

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
