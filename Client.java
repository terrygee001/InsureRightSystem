/**
 * Client class - represents a customer in the system.
 * 
 * Stores client details and manages their policies.
 * Also enforces the coverage rule using Assessable interface.
 */
public class Client implements Assessable {

    // ================= CLIENT ATTRIBUTES =================
    private String clientId;
    private String clientName;
    private double monthlyIncome;

    // max of 5 policies as required
    private Policy[] policies = new Policy[5];
    private int policyCount = 0;

    // ================= CONSTRUCTORS =================
    public Client() {}

    public Client(String clientId, String clientName, double monthlyIncome) throws Exception {
        setClientId(clientId);
        this.clientName = clientName;
        setMonthlyIncome(monthlyIncome);
    }

    // ================= GETTERS & SETTERS =================

    public String getClientId() {
        return clientId;
    }

    /**
     * validates CL-XXXX format
     */
    public void setClientId(String clientId) throws Exception {
        if (!clientId.matches("CL-\\d{4}")) {
            throw new Exception("Invalid Client ID format. Expected CL-XXXX");
        }
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    /**
     * income must be positive (used in coverage rule)
     */
    public void setMonthlyIncome(double monthlyIncome) throws Exception {
        if (monthlyIncome <= 0) {
            throw new Exception("Income must be positive");
        }
        this.monthlyIncome = monthlyIncome;
    }

    // ================= POLICY MANAGEMENT =================

    /**
     * Adds a policy if:
     * - max limit not exceeded
     * - no duplicate ID
     * - coverage rule is still satisfied
     */
    public void addPolicy(Policy policy) throws Exception {

        if (policyCount >= 5) {
            throw new Exception("Maximum policy limit reached (5)");
        }

        // check for duplicate policy IDs
        for (int i = 0; i < policyCount; i++) {
            if (policies[i] != null &&
                policies[i].getPolicyId().equals(policy.getPolicyId())) {
                throw new Exception("Duplicate policy ID");
            }
        }

        // temporarily add
        policies[policyCount++] = policy;

        // validate coverage rule after adding
        if (!isWithinCoverageLimit()) {
            policyCount--; // rollback
            policies[policyCount] = null;

            throw new Exception(
                "Coverage rule violated - total premium exceeds 40% of income"
            );
        }
    }

    /**
     * Removes a policy using index
     */
    public void removePolicy(int index) throws Exception {

        if (index < 0 || index >= policyCount || policies[index] == null) {
            throw new Exception("Invalid policy index");
        }

        // shift left after removal
        for (int i = index; i < policyCount - 1; i++) {
            policies[i] = policies[i + 1];
        }

        policies[policyCount - 1] = null;
        policyCount--;
    }

    /**
     * Calculates total premium across all policies
     */
    public double totalPremium() {
        double total = 0;

        for (int i = 0; i < policyCount; i++) {
            if (policies[i] != null) {
                total += policies[i].monthlyPremium();
            }
        }

        return total;
    }

    /**
     * coverage rule: total premium must not exceed 40% of income
     */
    @Override
    public boolean isWithinCoverageLimit() {
        return totalPremium() <= (monthlyIncome * 0.4);
    }

    // ================= HELPER METHODS =================

    public int getPoliciesCount() {
        return policyCount;
    }

    public Policy getPolicy(int index) {
        if (index >= 0 && index < policyCount) {
            return policies[index];
        }
        return null;
    }

    /**
     * prints all policies (simple view)
     */
    public void printPolicies() {
        for (int i = 0; i < policyCount; i++) {

            if (policies[i] != null) {
                Policy p = policies[i];
                String type = p.getClass().getSimpleName().replace("Policy", "");

                System.out.printf("%d: %s (%s) Provider: %s Coverage: £%.2f Premium: £%.2f\n",
                        i + 1,
                        p.getPolicyId(),
                        type,
                        p.getProviderName(),
                        p.getCoverageAmount(),
                        p.monthlyPremium());
            }
        }
    }

    // ================= SUMMARY OUTPUT =================

    /**
     * prints formatted client summary (matches assignment format closely)
     */
    @Override
    public void printSummary() {

        System.out.printf("\nClient: %s %s | Income: £%.2f/month | Policies: %d/5\n",
                clientId, clientName, monthlyIncome, policyCount);

        System.out.printf("Within coverage limit - %s (Total premium: £%.2f / Limit: £%.2f)\n\n",
                isWithinCoverageLimit() ? "YES" : "NO",
                totalPremium(),
                monthlyIncome * 0.4);

        if (policyCount == 0) {
            System.out.println("No policies registered.\n");
            return;
        }

        System.out.printf("%-10s %-10s %-15s %-12s %-15s\n",
                "PolicyID", "Type", "Provider", "Coverage", "MonthlyPremium");

        for (int i = 0; i < policyCount; i++) {

            Policy p = policies[i];

            if (p != null) {
                String type = p.getClass().getSimpleName().replace("Policy", "");

                System.out.printf("%-10s %-10s %-15s £%-11.2f £%-15.2f\n",
                        p.getPolicyId(),
                        type,
                        p.getProviderName(),
                        p.getCoverageAmount(),
                        p.monthlyPremium());
            }
        }

        System.out.println();
    }
}