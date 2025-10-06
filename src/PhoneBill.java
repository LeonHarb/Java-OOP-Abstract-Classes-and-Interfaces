// Assignment #7: Abstract Classes & Interfaces
// Challenge #1: By Leon Harb

public abstract class PhoneBill {
    private double monthlyRate;
    private double callRate;

    public PhoneBill(double monthlyRate) {
        this.monthlyRate = monthlyRate;
    }

    public double getMonthlyRate() {
        return monthlyRate;
    }

    public void setCallRate(double callRate) {
        this.callRate = callRate;
    }

    public double getCallRate() {
        return callRate;
    }

    public abstract double calculateBill(int time);
}
