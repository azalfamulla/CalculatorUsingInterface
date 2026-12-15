
public interface Operation {

    // Abstract method
    double apply(double a, double b);

    // Default method
    default String describe() {
        return "Performing operation: "
                + this.getClass().getSimpleName();
    }
}
