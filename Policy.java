/**
 * Abstract base class for all policy types in the system.
 * 
 * This class holds common attributes shared by all policies
 * and forces each subclass to implement its own premium calculation.
 */
public abstract class Policy {

    // Policy ID (expected format: PL-XXXX)
    protected String policyId;

    // Name of the insurance provider
    protected String providerName;

    // Coverage amount in pounds (£)
    protected double coverageAmount;

    /**
     * Default constructor
     */
    public Policy() {}

    /**
     * Parameterised constructor
     */
    public Policy(String policyId, String providerName, double coverageAmount) throws Exception {
        setPolicyId(policyId);
        setProviderName(providerName);
        setCoverageAmount(coverageAmount);
    }

    // ================= GETTERS =================

    public String getPolicyId() {
        return policyId;
    }

    public String getProviderName() {
        return providerName;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    // ================= SETTERS =================

    /**
     * Validates that policy ID follows PL-XXXX format
     */
    public void setPolicyId(String policyId) throws Exception {
        if (!policyId.matches("PL-\\d{4}")) {
            throw new Exception("Invalid Policy ID format. Expected PL-XXXX");
        }
        this.policyId = policyId;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    /**
     * Ensures coverage amount is positive
     */
    public void setCoverageAmount(double coverageAmount) {
        assert coverageAmount > 0 : "Coverage amount must be greater than 0";
        this.coverageAmount = coverageAmount;
    }

    // ================= CORE BEHAVIOUR =================

    /**
     * Each policy type must define how its monthly premium is calculated
     */
    public abstract double monthlyPremium();

    /**
     * Returns a formatted representation of the policy
     */
    @Override
    public String toString() {
        return String.format("%-10s %-12s £%.2f",
                policyId, providerName, coverageAmount);
    }
}