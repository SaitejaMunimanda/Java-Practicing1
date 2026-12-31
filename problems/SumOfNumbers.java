import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number : ");
        int n = sc.nextInt();
        
        // int n = 5;

        int result = 0;
        for (int i = 1; i <= n; i++) {
            result = result + i;   
        }
        System.out.println(result); 
    }
}
