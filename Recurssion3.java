import java.util.*;

class Recurssion3 {
    public static void main(String args[]) {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter First Number for sum:");
        int FirstNumber = sobj.nextInt();

        System.out.println("Enter Last Number for sum:");
        int LastNumber = sobj.nextInt();

        int sum = 0;  // ✅ initialize sum
        printSum(FirstNumber, LastNumber, sum);
    }

    public static void printSum(int FirstNumber, int LastNumber, int sum) {
        if (FirstNumber == LastNumber) {
            sum = sum + FirstNumber;
            System.out.println("Sum = " + sum);
            return;
        }

        sum = sum + FirstNumber;
        printSum(FirstNumber + 1, LastNumber, sum);
    }
}
