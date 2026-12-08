
public abstract class Equipment implements Rentable {

    private String id;
    private String name;
    private String type;
    private double dailyRate;
    private String status;

    // Constructor
    public Equipment(String id, String name, String type, double dailyRate) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getStatus() {
        return status;
    }

    public abstract double calculateFee(int days);

    public abstract double getExtraCharge(int days);

    public void displayInfo() {
        System.out.printf("%-8s %-20s %-15s PHP %-10.2f %-12s%n",
            id, name, type, dailyRate, status);
    }

    @Override
    public boolean rent(int days) {

        if (days < 1 || !status.equalsIgnoreCase("Available")) {
            return false;
        }

        status = "Rented";
        return true;
    }

    @Override
    public void returnItem() {
        status = "Available";
    }
}
