
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        //One interface reference demonstrates polymorphism.
        Operation operation ;
        //Keep displaying the menu until the user selects Exit.
        while(true){    
            System.out.println("===== JAVA CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            //Exit the loop when option 5 is selected.
            if (choice == 5){
                System.out.println("Exiting Calculator. Goodbye!");
                break;
            }

            double a, b;
            //Rejects invalid choice before asking for operands.
            if (choice < 1 || choice > 4){
                System.out.println("Invalid menu choice!");
                continue;
            }

            System.out.print("Enter first number: ");
            a = sc.nextDouble();

            System.out.print("Enter second number: ");
            b = sc.nextDouble();

            //Selects the implementation for the requested operation.
            switch (choice) {

                case 1:
                    operation = new Add();
                    break;

                case 2:
                    operation = new Substract();
                    break;

                case 3:
                    operation = new Multiply();
                    break;

                case 4:
                    operation = new Divide();
                    break;

                default:
                    //The range check above makes this unreachable.
                    System.out.println("Invalid choice!");
                    
                    continue;
            }
            //Calls the inherited default method and polymorphic apply().
            System.out.println(operation.describe());
        
        try {
            System.out.println("Result: " + operation.apply(a, b));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

        sc.close();
    }
}
