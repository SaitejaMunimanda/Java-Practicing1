package operators;

public class TernaryOperator {
    public static void main(String[] args){
        int num = 5;

        // tocheck even or odd
        // if(num%2==0){
        //     System.out.println(num + " is even");
        // }else {
        //     System.out.println(num +" is odd");
        // }

        String result = num%2==0 ? num + " is Even":num + " is Odd"; 
        System.out.println(result);
    }
}
