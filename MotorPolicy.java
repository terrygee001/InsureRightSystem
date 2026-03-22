/**
 * Represents a motor insurance policy.
 * Includes vehicle value and no-claims discount.
 */
public class MotorPolicy extends Policy {

    private double vehicleValue;
    private int yearsNoClaims;

    // cache premium to avoid recalculating repeatedly
    private double premium;

    public MotorPolicy() {}

    public MotorPolicy(String policyId, String providerName, double coverageAmount,
                       double vehicleValue, int yearsNoClaims) throws Exception {
        super(policyId, providerName, coverageAmount);
        setVehicleValue(vehicleValue);
        setYearsNoClaims(yearsNoClaims);
        calculatePremium(); // initial calculation
    }

    // ================= setters =================

    public void setVehicleValue(double vehicleValue) {
        assert vehicleValue > 0 : "Vehicle value must be positive";
        this.vehicleValue = vehicleValue;
        calculatePremium(); // update when value changes
    }

    public void setYearsNoClaims(int yearsNoClaims) {
        assert yearsNoClaims >= 0 : "Years cannot be negative";
        this.yearsNoClaims = yearsNoClaims;
        calculatePremium(); // update when years change
    }

    // ================= core logic =================

    /**
     * Calculates premium and applies discount (max 50%)
     */
    private void calculatePremium() {

        double basePremium = (coverageAmount * 0.004) + (vehicleValue * 0.002);

        // 10% discount per year, capped at 50%
        double discount = Math.min(yearsNoClaims * 0.1, 0.5);

        premium = basePremium * (1 - discount);
    }

    /**
     * returns cached value
     */
    @Override
    public double monthlyPremium() {
        return premium;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s £%.2f",
                super.toString(), "Motor", premium);
    }
}