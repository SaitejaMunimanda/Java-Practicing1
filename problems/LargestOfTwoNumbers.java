import java.util.Scanner;

public class LargestOfTwoNumbers {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number1 : ");
        int num1 = sc.nextInt();
        System.out.print("Enter a Number2 : ");
        int num2 = sc.nextInt();

        if(num1>num2){
            System.out.println(num1+" Largest Number");
        }else if(num2 > num1){
            System.out.println(num2+" Largest Number");
        }else {
            System.out.println("Both are equal");
        }
    }
}
