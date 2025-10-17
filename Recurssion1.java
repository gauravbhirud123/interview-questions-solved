//print Numbers from 5 to 1
import java.util.*;
class Recurssion1
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Number");
        int No = sobj.nextInt();

        printNumber(No);
   
    }

    public static void printNumber(int no)
    {
        if(no == 0)
        {
            return;
        }
        
        System.out.println(no);
        printNumber(no-1);
          
    }
}