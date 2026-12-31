package oops;

class Mobile {

    String brand = "iPhone";

    static String name = "Smartphone";

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Name: " + name);
    }

    static void show() {
        System.out.println("Name: " + name);
    }
}

public class StaticMethod {

    public static void main(String[] args) {

        Mobile.show();

        Mobile obj = new Mobile();
        obj.display();
    }
}
