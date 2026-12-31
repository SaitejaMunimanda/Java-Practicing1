public class PalindromeNumber {
    public static void main(String[] args) {
        int num = 121;
        int original = num;
        int reverse = 0;
        while(num > 0){
            int last = num % 10;
            reverse = reverse * 10 + last;
            num = num / 10;
        }
        System.out.println(reverse);

        if(reverse == original){
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}
