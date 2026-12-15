
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Operation operation ;

        while(true){    
            System.out.println("===== JAVA CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 5){
                System.out.println("Exiting Calculator. Goodbye!");
                break;
            }

            double a, b;
            

            System.out.print("Enter first number: ");
            a = sc.nextDouble();

            System.out.print("Enter second number: ");
            b = sc.nextDouble();

        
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
                    System.out.println("Invalid choice!");
                    
                    continue;
            }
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
