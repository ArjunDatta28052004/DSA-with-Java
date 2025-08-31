
import java.util.Scanner;

class BitManipulation{
    public static void main(String[] args) {
        // Get a bit at ith position
        // 1. Bit mask --> 1 << i
        // 2. AND Operation --> Bit mask && n(number)
        // if after operation number is all 0s then the bit at ith position is 0
        // else the bit was 1

         int n = 5; // 0101
         int position = 3;
         int bitMask = 1 << position;

         if((bitMask & n) == 0){
            System.out.println("The Bit was 0");
         }else{
            System.out.println("The Bit was 1");
         }

        //set bit at ith position
        // 1. Bit Mask: 1<<i
        // 2. OR Operation of Bitmask and n
        // the original number was modified

        int pos = 1;
        bitMask = 1 << pos;

        int newNumber = bitMask | n;
        System.out.println("The new number is: "+ newNumber);


        // clear bit at ith position
        // 1. BitMask: 1<<i
        // 2. Operation: AND with NOT(of BitMask)

        int newPos = 2; // n = 5 -> 0101
        int newBitMask = 1 << newPos;
        int notBitMask = ~(newBitMask);
        newNumber = n & notBitMask;
        System.out.println("After Clear Bit Operation: "+newNumber);

        // Update Bit at ith position
        // 1. to make 0 --> use clear operation
        // 2. to make 1 --> use set operation

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        n = sc.nextInt();
        System.out.print("Enter the Bit you want to update (0 or 1): ");
        int inputBit = sc.nextInt();
        switch (inputBit) {
            case 0:
                System.out.print("Enter the position: ");
                int posi = sc.nextInt();
                bitMask = 1 << posi;
                notBitMask = ~bitMask;
                System.out.println("The updated number is: "+(notBitMask & n));
                break;
            case 1:
                System.out.print("Enter the position: ");
                int posi1 = sc.nextInt();
                bitMask = 1 << posi1;
                System.out.println("The updated number is: "+(bitMask | n));
                break;
            default:
                throw new AssertionError();
        }


    }
}