public class SumOfDigits {
    public static void main(String[] args){
        int num = 12346;
        int result = 0;
        while(num>0){
            int last = num % 10;
            result += last;
            num = num / 10;
        }
        System.out.println(result);
    }
}
