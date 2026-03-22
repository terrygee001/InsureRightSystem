/**
 * This is the Client class
 * It implements Assessable interface
 * It also manages client information and policies
 */
public class Client implements Assessable {

    // ================= CLIENT ATTRIBUTES =================
    private String clientId;           
    private String clientName;
    private double monthlyIncome;

    private Policy[] policies = new Policy[5]; // This can take maximum of 5 policies
    private int policyCount = 0;

    // ================= CONSTRUCTORS =================
    public Client() {}

    public Client(String clientId, String clientName, double monthlyIncome) throws Exception {
        setClientId(clientId);
        this.clientName = clientName;
        setMonthlyIncome(monthlyIncome);
    }

    // ================= GETTERS & SETTERS =================
    public String getClientId() { return clientId; }

    public void setClientId(String clientId) throws Exception {
        if (!clientId.matches("CL-\\d{4}")) {
            throw new Exception("Invalid Client ID format. Expected: CL-XXXX");
        }
        this.clientId = clientId;
    }

    public String getClientName() { return clientName; }
    public void setClientName(String clientName) { this.clientName = clientName; }

    public double getMonthlyIncome() { return monthlyIncome; }

    public void setMonthlyIncome(double monthlyIncome) throws Exception {
        if (monthlyIncome <= 0) {
            throw new Exception("Income must be positive");
        }
        this.monthlyIncome = monthlyIncome;
    }

    // ================= POLICY MANAGEMENT =================
    public void addPolicy(Policy policy) throws Exception {
        if (policyCount >= 5) throw new Exception("Maximum policy limit reached (5 policies)");

        // Check for duplicates safely
        for (int i = 0; i < policyCount; i++) {
            if (policies[i] != null && policies[i].getPolicyId().equals(policy.getPolicyId())) {
                throw new Exception("Duplicate policy ID");
            }
        }

        policies[policyCount++] = policy;

        if (!isWithinCoverageLimit()) {
            policyCount--;
            policies[policyCount] = null;
            throw new Exception("Coverage rule violated: total premium exceeds 40% of monthly income");
        }
    }

    public void removePolicy(int index) throws Exception {
        if (index < 0 || index >= policyCount || policies[index] == null) {
            throw new Exception("Invalid policy index or policy already removed");
        }

        // This will shift the policies left after removal
        for (int i = index; i < policyCount - 1; i++) {
            policies[i] = policies[i + 1];
        }
        policies[policyCount - 1] = null;
        policyCount--;
    }

    public double totalPremium() {
        double total = 0;
        for (int i = 0; i < policyCount; i++) {
            if (policies[i] != null) total += policies[i].monthlyPremium();
        }
        return total;
    }

    @Override
    public boolean isWithinCoverageLimit() {
        return totalPremium() <= (monthlyIncome * 0.4);
    }

    // ================= ADDITIONAL METHODS =================
    public int getPoliciesCount() { return policyCount; }

    public Policy getPolicy(int index) {
        if (index >= 0 && index < policyCount) return policies[index];
        return null;
    }

    public void printPolicies() {
        // This Displays 1-based numbering for user clarity
        for (int i = 0; i < policyCount; i++) {
            if (policies[i] != null) {
                Policy p = policies[i];
                String type = p.getClass().getSimpleName().replace("Policy", "");
                System.out.printf("%d: %s (%s) Provider: %s Coverage: £%.2f Premium: £%.2f\n",
                        i + 1,  // 1-based for display
                        p.getPolicyId(),
                        type,
                        p.getProviderName(),
                        p.getCoverageAmount(),
                        p.monthlyPremium());
            }
        }
    }

    // ================= SUMMARY OUTPUT =================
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