package oops;

public class ClassAndObject {
    String brand;
    String color;
    float price;
    
    void takingPhotos(){
        System.out.println("Taking Photos");
    }
    void calling(){
        System.out.println("Calling");
    }
    void display(){
        System.out.println("Details of " + brand + " Phone");
        System.out.println("Brand : " + brand);
        System.out.println("Color : " + color);
        System.out.println("Price : " + price);
        System.out.println("=============================");
    }

    public static void main(String[] args) {
        ClassAndObject m1 = new ClassAndObject();
        m1.brand = "Samsung";
        m1.color = "Black";
        m1.price = 100.0f;
        m1.display();

        ClassAndObject m2 = new ClassAndObject();
        m2.brand = "iphone";
        m2.color = "white";
        m2.price = 1000000.04512f;
        m2.display();



    }
}

