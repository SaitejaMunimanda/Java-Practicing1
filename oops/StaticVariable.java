package oops;

class Mobile{
    String brand;
    int price;
    static String name;
    // static String name = "phone";

    void display(){
        System.out.println(brand + " : " + price + " : " + name);
    }
}

public class StaticVariable {
    public static void main(String[] args) {

        Mobile.name = "Smartphone";


        Mobile obj1 = new Mobile();
        obj1.brand = "iphone";
        obj1.price = 1000000;
        

        Mobile obj2 = new Mobile();
        obj2.brand = "realme";
        obj2.price = 10000;
        

        Mobile obj3 = new Mobile();
        obj3.brand = "samsng";
        obj3.price = 10000;
        

        obj1.display();
        obj2.display();
        obj3.display();


        
    }
}
