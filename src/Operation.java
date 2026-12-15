// Common interface for all calculator operations.
public interface Operation {
    //Performs the selected operation on the two numbers.
    // Abstract method
    double apply(double a, double b);

    // Shared Default description inherited by implementing classes.
    default String describe() {
        return "Performing operation: "
                + this.getClass().getSimpleName();
    }
}
