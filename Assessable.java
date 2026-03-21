/**
 * Interface for assessing client coverage rules
 */
public interface Assessable {

    /**
     * Checks if client meets coverage rule
     */
    boolean isWithinCoverageLimit();

    /**
     * Prints summary of client details
     */
    void printSummary();
}