/**
 * This file represents the health insurance policy.
 * It includes age-based premium calculation and pre-existing condition surcharge.
 */
public class HealthPolicy extends Policy {

    private int age;
    private boolean preExisting;

    public HealthPolicy() {}

    public HealthPolicy(String policyId, String providerName, double coverageAmount,
                        int age, boolean preExisting) throws Exception {
        super(policyId, providerName, coverageAmount);
        setAge(age);
        this.preExisting = preExisting;
    }

    public int getAge() {
        return age;
    }

    /**
     * This will validate age range
     */
    public void setAge(int age) {
        assert age >= 0 && age <= 120 : "Age must be between 0 and 120";
        this.age = age;
    }

    public boolean isPreExisting() {
        return preExisting;
    }

    public void setPreExisting(boolean preExisting) {
        this.preExisting = preExisting;
    }

    /**
     * This calculates premium based on age factor and condition
     */
    @Override
    public double monthlyPremium() {
        double ageFactor;

        if (age < 40) ageFactor = 1.0;
        else if (age < 60) ageFactor = 1.5;
        else ageFactor = 2.0;

        double premium = coverageAmount * 0.005 * ageFactor;

        if (preExisting) {
            premium *= 1.2; // 20% surcharge
        }

        return premium;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s £%.2f",
                super.toString(), "Health", monthlyPremium());
    }
}