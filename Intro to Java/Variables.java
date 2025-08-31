class Variables{
    public static void main(String args[]){

        // variables
        String name = "Arjun";
        int a = 25;
        int b = 10;
        
        double price = 10.99;

        // Java is a statically typed language
        // Data types(Primitive): int, double, float, char, boolean, byte, short, long
        // Data types(Non-Primitive): Arrays, Classes, Interfaces. String, Objects

        int sum = a + b;
        System.out.println("Sum: " + sum);
        System.out.println("Name: " + name);

        // a x b / a - b = ?
        a = 10;
        b = 5;
        int result = (a * b) / (a - b);
        int result1 = a * b / a - b;
        System.out.println("Result1: " + result1);
        System.out.println("Result: " + result);

    }
}