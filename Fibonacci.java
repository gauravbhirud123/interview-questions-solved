import java.util.*;

class Fibonacci
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter range to print series");
        int Range = sobj.nextInt();

        int first = 0;
        int second = 1;
        int next = 0;

        System.out.println("Fibonacci Series is : ");

        for(int i=0;i<=Range;i++)
        {
            System.out.print(first  +  " ");
            next = second + first;
            first = second;
            second = next;
        }
    }
}