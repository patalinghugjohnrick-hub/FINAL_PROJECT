public class Generator extends Equipment {

    public Generator(String id, String name, String type, double dailyRate) {
        super(id, name, type, dailyRate);
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge();
    }

    @Override
    public double getExtraCharge() {
        return 500.00;
    }
}
