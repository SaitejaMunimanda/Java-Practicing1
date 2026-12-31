import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();
        // int num = 2;

        for(int i=1;i<=10;i++){
            int result = num * i;
            System.out.println(num + " * " + i + " = " + result);
        }
        sc.close();        
    }
}
