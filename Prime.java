import java.util.*;
class Prime
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the number");
        int Number = sobj.nextInt();

        boolean isPrime = true;

        if(Number <= 1)
        {
            isPrime = false;
        }
        else
        {
            for(int i=2;i<=Number/2;i++)
            {
                if(Number%i == 0)
                {
                    isPrime = false;
                    break;
                }
            }
        }

        if(isPrime)
        {
            System.out.println(Number + " is a prime number");
        }
        else
        {
            System.out.println(Number +" is not a prime number");
        }


    }
}