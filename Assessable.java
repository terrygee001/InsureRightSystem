/**
 * Interface used to check client eligibility based on coverage rules.
 * Any class implementing this must define how the rule is applied
 * and how the client summary is displayed.
 */
public interface Assessable {

    /**
     * returns true if the client satisfies the 40% coverage rule
     */
    boolean isWithinCoverageLimit();

    /**
     * prints a formatted summary of the client and their policies
     */
    void printSummary();
}