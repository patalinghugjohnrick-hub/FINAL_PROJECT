public class KeyBoard extends Equipment {

    public KeyBoard(String id, String name, String type, double dailyRate) {
        super(id, name, type, dailyRate);
    }

    @Override
    public double getExtraCharge(int days) {
        return 0.00;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}
