/**
 * Abstract class representing a generic insurance policy.
 * This class serves as the base for all policy types.
 * 
 * Demonstrates:
 * - Abstraction
 * - Encapsulation
 * - Method overriding (toString)
 */
public abstract class Policy {

    // Unique policy ID (Format: PL-XXXX)
    protected String policyId;

    // Name of insurance provider
    protected String providerName;

    // Coverage amount in pounds (£)
    protected double coverageAmount;

    /**
     * Default constructor
     */
    public Policy() {}

    /**
     * Parameterized constructor
     * @param policyId Unique ID of policy
     * @param providerName Insurance provider
     * @param coverageAmount Amount covered
     * @throws Exception if ID format is invalid
     */
    public Policy(String policyId, String providerName, double coverageAmount) throws Exception {
        setPolicyId(policyId);
        setProviderName(providerName);
        setCoverageAmount(coverageAmount);
    }

    // ================= GETTERS & SETTERS =================

    public String getPolicyId() {
        return policyId;
    }

    /**
     * Validates policy ID format
     */
    public void setPolicyId(String policyId) throws Exception {
        if (!policyId.matches("PL-\\d{4}")) {
            throw new Exception("Invalid Policy ID format. Expected: PL-XXXX");
        }
        this.policyId = policyId;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    /**
     * Ensures coverage amount is valid
     */
    public void setCoverageAmount(double coverageAmount) {
        assert coverageAmount > 0 : "Coverage amount must be positive";
        this.coverageAmount = coverageAmount;
    }

    // ================= ABSTRACT METHOD =================

    /**
     * Calculates the monthly premium of a policy
     * @return monthly premium value
     */
    public abstract double monthlyPremium();

    /**
     * Returns a formatted string representation of policy
     */
    @Override
    public String toString() {
        return String.format("%-10s %-10s £%.2f", policyId, providerName, coverageAmount);
    }
}