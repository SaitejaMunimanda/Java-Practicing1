public class CountDigits {
    public static void main(String[] args) {
        int num = 123456;
        int result = 0;
        if(num == 0){
            result = 1;
        }else{

            while(num > 0){
                //int last = num % 10;
                result++;
                num = num / 10;
            }
        }
        System.out.println(result);
    }
}
