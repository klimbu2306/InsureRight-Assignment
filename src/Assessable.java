public interface Assessable {
    // all Policy subclasses must implement these through polymorphism
    boolean isWithinCoverageLimit();
    void printSummary();
}