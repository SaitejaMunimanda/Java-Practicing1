package ControlStatements;

public class DoWhileLoop {
    public static void main(String[] args) {

        int pin = 1234;

        do {
            System.out.println("Enter your ATM PIN");

            if (pin == 1234) {
                System.out.println("Correct PIN");
            }
            
        } while (pin != 1234);

        System.out.println("Transaction started");
    }
}
