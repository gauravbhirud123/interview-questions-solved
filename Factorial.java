import java.util.*;

class Factorial
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);
        
        System.out.println("Enter Number For Factorial");
        int Number = sobj.nextInt();

        int Factorial = 1;

        for(int i=1;i<=Number;i++)
        {
            Factorial = Factorial*i;
        }

        System.out.println("Factorial is : " +Factorial);
    }
}