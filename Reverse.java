import java.util.*;

class Reverse
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Number");
        int Number = sobj.nextInt();

        int rev = 0;
        int digit = 0;
        
        while(Number != 0)
        {
            digit = Number%10;
            rev = (rev*10)+digit;
            Number = Number/10;
        }

        System.out.println("Reverse : " +rev); 
    }
}