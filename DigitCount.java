import java.util.*;

class DigitCount
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Number");
        int Number = sobj.nextInt();

        
        int Count = 0;
        
        while(Number != 0)
        {
            
            Number = Number/10;
            Count++;
        }

        System.out.println("Digit Count is : "+Count);
    }
}