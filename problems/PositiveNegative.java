package problems;
import java.util.Scanner;

public class PositiveNegative {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : " );
        int number = sc.nextInt();
        
        // int number = -14;

        if(number<0){
            System.out.println(number +" Negative number");
        }else if(number>0) {
            System.out.println(number + " Positive number");
        }else{
            System.out.println(number + " Number is zero");
        }
    }
}
