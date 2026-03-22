/**
 * Interface for assessing client coverage rules
 */
public interface Assessable {

    /**
     * This checks if client meets the coverage rule
     */
    boolean isWithinCoverageLimit();

    /**
     * This will print summary of client details
     */
    void printSummary();
}