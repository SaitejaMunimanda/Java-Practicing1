// package Arrays;
class Student{
    String name;
    int age;
    int marks;

    // void display(){
    //     System.out.println(name + age);
    // }
}
public class ArraysObject {
    public static void main(String[] args) {
        Student obj1 = new Student();
        obj1.name = "Charan";
        obj1.age = 21;
        obj1.marks = 45;

        // obj1.display();

        Student obj2 = new Student();
        obj2.name = "Sravan";
        obj2.age = 18;
        obj2.marks = 45;

        Student obj3 = new Student();
        obj3.name = "Sai Teja";
        obj3.age = 22;
        obj3.marks = 45;

        Student[] students = new Student[3];
        students[0] = obj1;
        students[1] = obj2;
        students[2] = obj3;

        // for(Student n : students){
        //     System.out.print(n.name + " : " + n.age);
        //     System.out.println();
        // }

        for(int i=0;i<students.length;i++){
            System.out.print(students[i].name + " : "+students[i].age);
            System.out.println();
        }
        
        
    }
}
