public class Generator extends Equipment {

    private static final double Fuel = 500.00;

    public Generator(String id, String name, String type, double dailyRate) {
        super(id, name, type, dailyRate);
    }

    @Override
    public double getExtraCharge(int days) {
        return Fuel;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}
