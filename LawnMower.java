    public class LawnMower extends Equipment {
            
    private static final double CleaningFee = 100.00;
    private static final double FuelFee = 50.00;

    public LawnMower(String id, String name, String type, double dailyRate) {
        super(id, name, type, dailyRate);
    }

    @Override
    public double getExtraCharge(int days) {
        return CleaningFee + (FuelFee * days);
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}