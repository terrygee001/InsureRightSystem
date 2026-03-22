/**
 * HealthPolicy class.
 * 
 * Handles premium calculation based on age and
 * whether the client has any pre-existing condition.
 */
public class HealthPolicy extends Policy {

    private int age;
    private boolean preExisting;

    // cache for premium (avoids recalculating every time)
    private double premium;

    public HealthPolicy() {}

    public HealthPolicy(String policyId, String providerName, double coverageAmount,
                        int age, boolean preExisting) throws Exception {
        super(policyId, providerName, coverageAmount);
        setAge(age);
        this.preExisting = preExisting;
        calculatePremium(); // compute once
    }

    public int getAge() {
        return age;
    }

    public boolean isPreExisting() {
        return preExisting;
    }

    /**
     * basic validation for age
     */
    public void setAge(int age) {
        assert age >= 0 && age <= 120 : "Age must be between 0 and 120";
        this.age = age;
        calculatePremium(); // update premium when age changes
    }

    public void setPreExisting(boolean preExisting) {
        this.preExisting = preExisting;
        calculatePremium(); // update premium when condition changes
    }

    /**
     * internal method to compute premium
     */
    private void calculatePremium() {

        double ageFactor;

        if (age < 40) {
            ageFactor = 1.0;
        } else if (age < 60) {
            ageFactor = 1.5;
        } else {
            ageFactor = 2.0;
        }

        premium = coverageAmount * 0.005 * ageFactor;

        if (preExisting) {
            premium *= 1.2;
        }
    }

    /**
     * returns cached premium
     */
    @Override
    public double monthlyPremium() {
        return premium;
    }

    @Override
    public String toString() {
        return String.format("%s %-10s £%.2f",
                super.toString(), "Health", premium);
    }
}