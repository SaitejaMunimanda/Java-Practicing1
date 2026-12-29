package oops;

public class Methods {

    // void welcome(){
    //     System.out.println("Welcome to java programming!");
    // }
    // void square(int num){
    //     System.out.println("Square of " + num + " is "+(num * num));
    // }

    // int getAge(){
    //     return 21;
    // }

    int add(int num1,int num2){
        return num1+num2;
    }

    public static void main(String[] args) {
        // Methods obj = new Methods();
        // obj.welcome();
        // Methods obj1 = new Methods();
        // obj1.square(5);

        // Methods obj2 = new Methods();
        // int result = obj2.getAge();
        // System.out.println("My age is "+result);

        Methods obj3 = new Methods();
        int num1 = 10;
        int num2 = 30;
        int result = obj3.add(num1,num2);
        System.out.println(result);
        
    }
    
}

