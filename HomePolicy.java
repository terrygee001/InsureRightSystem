/**
 * Represents a home insurance policy.
 * Includes property size and flood risk surcharge.
 */
public class HomePolicy extends Policy {

    private double propertySqm;
    private boolean floodRisk;

    public HomePolicy() {}

    public HomePolicy(String policyId, String providerName, double coverageAmount,
                      double propertySqm, boolean floodRisk) throws Exception {
        super(policyId, providerName, coverageAmount);
        setPropertySqm(propertySqm);
        this.floodRisk = floodRisk;
    }

    public void setPropertySqm(double propertySqm) {
        assert propertySqm > 0 : "Property size must be positive";
        this.propertySqm = propertySqm;
    }

    /**
     * Applies 30% surcharge if flood risk is true
     */
    @Override
    public double monthlyPremium() {
        double premium = coverageAmount * 0.003 * (propertySqm / 50);

        if (floodRisk) {
            premium *= 1.3;
        }

        return premium;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s £%.2f",
                super.toString(), "Home", monthlyPremium());
    }
}