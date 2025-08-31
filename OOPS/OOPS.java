class Pen{
    String color;
    String type; // ballpoint; gel

    public  void write(){
        System.out.println("Writing Something with "+ this.type+" pen");
    }
    public void printColor(){
        System.out.println(this.color);
    }
}

class Student{
    String name;
    int age;

    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);

    }
    // constructor --> doesnt have any return type --> usually default
    Student(){
        System.out.println("Constructor Called..");
    }
    // Copy Constructor
    Student(Student s2){
        this.name = s2.name;
        this.age = s2.age;
    }
}

public class OOPS{

    public static void main(String[] args) {
        Pen pen1 = new Pen();
        pen1.color = "Blue";
        pen1.type = "Gel";

        Pen pen2 = new Pen();
        pen2.color = "Black";
        pen2.type = "Ball Point";

        pen1.write();
        pen1.printColor();

        pen2.write();
        pen2.printColor();

        Student sd1 = new Student();
        sd1.name = "Arjun";
        sd1.age = 21;

        Student sd2 = new Student(sd1);
        sd2.printInfo();
    }

}