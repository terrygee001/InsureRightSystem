/**
 * Represents a home insurance policy.
 * Includes property size and flood risk surcharge.
 */
public class HomePolicy extends Policy {

    private double propertySqm;
    private boolean floodRisk;

    // cache premium
    private double premium;

    public HomePolicy() {}

    public HomePolicy(String policyId, String providerName, double coverageAmount,
                      double propertySqm, boolean floodRisk) throws Exception {
        super(policyId, providerName, coverageAmount);
        setPropertySqm(propertySqm);
        this.floodRisk = floodRisk;
        calculatePremium(); // initial calculation
    }

    // ================= setters =================

    public void setPropertySqm(double propertySqm) {
        assert propertySqm > 0 : "Property size must be positive";
        this.propertySqm = propertySqm;
        calculatePremium(); // update when size changes
    }

    public void setFloodRisk(boolean floodRisk) {
        this.floodRisk = floodRisk;
        calculatePremium(); // update when risk changes
    }

    // ================= core logic =================

    /**
     * Calculates premium based on property size
     * and applies surcharge if flood risk is true
     */
    private void calculatePremium() {

        premium = coverageAmount * 0.003 * (propertySqm / 50);

        // add 30% if property is in flood risk area
        if (floodRisk) {
            premium *= 1.3;
        }
    }

    @Override
    public double monthlyPremium() {
        return premium;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s £%.2f",
                super.toString(), "Home", premium);
    }
}