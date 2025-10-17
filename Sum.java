import java.util.*;

class Sum
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter The Size Of Array");
        int size = sobj.nextInt();

        int Arr[] = new int[size];

        System.out.println("Enter Array Element");

        int sum = 0;
        try{
        for(int i=0;i<size;i++)
        {
            Arr[i] = sobj.nextInt();
            sum = sum + num;
        }
        }catch(InputMismatchException obj)
        {
            System.out.println("Invalid Number : "+obj);
        }

        System.out.println("Sum of array is : "+sum);
    }
}