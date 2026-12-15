//Implements division and prevents division by zero.
public class Divide implements Operation {

    @Override
    public double apply(double a, double b) {

        if (b == 0) {
            throw new ArithmeticException(
                "Division by zero is not allowed!"
            );
        }

        return a / b;
    }
}
