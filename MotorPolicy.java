/**
 * Represents a motor insurance policy.
 * Includes vehicle value and no-claims discount.
 */
public class MotorPolicy extends Policy {

    private double vehicleValue;
    private int yearsNoClaims;

    public MotorPolicy() {}

    public MotorPolicy(String policyId, String providerName, double coverageAmount,
                       double vehicleValue, int yearsNoClaims) throws Exception {
        super(policyId, providerName, coverageAmount);
        setVehicleValue(vehicleValue);
        setYearsNoClaims(yearsNoClaims);
    }

    public void setVehicleValue(double vehicleValue) {
        assert vehicleValue > 0 : "Vehicle value must be positive";
        this.vehicleValue = vehicleValue;
    }

    public void setYearsNoClaims(int yearsNoClaims) {
        assert yearsNoClaims >= 0 : "Years cannot be negative";
        this.yearsNoClaims = yearsNoClaims;
    }

    /**
     * Premium includes discount capped at 50%
     */
    @Override
    public double monthlyPremium() {
        double premium = (coverageAmount * 0.004) + (vehicleValue * 0.002);

        double discount = Math.min(yearsNoClaims * 0.1, 0.5);
        premium *= (1 - discount);

        return premium;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s £%.2f",
                super.toString(), "Motor", monthlyPremium());
    }
}