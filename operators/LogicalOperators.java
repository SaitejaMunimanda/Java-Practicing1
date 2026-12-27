package operators;

public class LogicalOperators {
    public static void main(String[] args) {
        // && , || , !
        int age = 22; // Checks whether both conditions are true.
        // If both conditions are true, it returns true.
        System.out.println(age >= 18 && age <= 30);

        int marks = 85; // Checks whether at least one condition is true.
        // If any one condition is true, it returns true. 
        System.out.println(marks >= 90 || marks >= 40);

        boolean isJavaEasy = true; // Reverses the Boolean value (true becomes false and vice versa).
        System.out.println(!isJavaEasy);
    }
}
