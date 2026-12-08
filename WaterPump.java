public class WaterPump extends Equipment {

    private static final double Maintenance = 0.10;

    public WaterPump(String id, String name, String type, double dailyRate) {
        super(id, name, type, dailyRate);
    }

    @Override
    public double getExtraCharge(int days) {
        return getDailyRate() * days * Maintenance;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}