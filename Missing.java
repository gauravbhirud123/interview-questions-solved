import java.util.*;

class Missing
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Size Of Array");
        int size = sobj.nextInt();

        int Arr[] = new int[size];
        int sum = 0;

        System.out.println("Enter Array Element");
        for(int i=0;i<size;i++)
        {
            Arr[i] = sobj.nextInt();
            sum = sum + Arr[i];
        }

        int n = size + 1;
        int expectedSum = n*(n+1)/2;
        int missing = expectedSum - sum;
        System.out.println("Missing Number is : "+missing);
    }
}