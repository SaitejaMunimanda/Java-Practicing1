public class MethodOverloading {

    int add(int n1,int n2){
        return n1 + n2;
    }
    int add(int n1,int n2,int n3){
        return n1 + n2 + n3;
    }
    double add(double n1,double n2){
        return n1 + n2;
    }
    public static void main(String[] args) {
        MethodOverloading obj = new MethodOverloading();
        int result = obj.add(10,20);
        System.out.println(result);
    }
}
