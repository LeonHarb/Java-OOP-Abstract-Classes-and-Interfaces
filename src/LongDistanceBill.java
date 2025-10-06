// Assignment #7: Abstract Classes & Interfaces
// Challenge #1: By Leon Harb

public class LongDistanceBill extends PhoneBill {

    public LongDistanceBill(double callRate, double monthlyRate) {
        super(monthlyRate);
        setCallRate(callRate);
    }

    @Override
    public double calculateBill(int time) {
        return getCallRate() * time + getMonthlyRate();
    }
}
