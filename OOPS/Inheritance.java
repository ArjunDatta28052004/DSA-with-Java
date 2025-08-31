// types of Inheritance:
// 1. Single Level Inheritance
class Shape{
    public void area(){
        System.out.println("Displays area");
    }
}

class Triangle extends Shape{
    public void area(int l, int h){
        System.out.println(0.5*l*h);
    }
}

// 2. Multilevel Inheritance
class EquilateralTriangle extends Triangle{
    public void area(int l, int h){
        System.out.println(0.5*l*h);
    }
}

// 3. Hierarchical Inheritance
class Circle extends Shape{
    public void area(int radius){
        System.out.println(3.14*radius*radius);
    }
}
// 4. Multiple inheritance doesnt exist in JAVA but we use Interfaces to implement that


public class Inheritance{
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        t1.area();
        t1.area(2, 3);

        EquilateralTriangle t2 = new EquilateralTriangle();
        t2.area();
        t2.area(4, 5);

        Circle c = new Circle();
        c.area();
        c.area(5);
        
    }
}
