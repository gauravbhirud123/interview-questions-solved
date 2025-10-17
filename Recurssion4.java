//print factorial of number

import java.util.*;

class Recurssion4
{
    public static void main(String arg[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Number For Factorial");
        int no = sobj.nextInt();
        
        int factorial = 1;

        printFactorial(no,factorial);

    }

    public static void printFactorial(int no,int factorial)
    {
        if(no == 1)
        {
            factorial = factorial * no;
            System.out.println("Factorial is : "+factorial);
            return;
        }

        factorial = factorial * no;
        printFactorial(no-1,factorial);
    }
}