import java.util.*;

class SecondLargest
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Size of array");
        int size = sobj.nextInt();

        int Arr[] = new int[size];

        System.out.println("Enter Array Element");
        for(int i=0;i<size;i++)
        {
            Arr[i] = sobj.nextInt();
        }

        int Max = Arr[0];
        int SecondMax = Arr[0];

        for(int i=0;i<size;i++)
        {
            if(Arr[i] > Max)
            {
                Max = Arr[i];
            }
        }

        System.out.println("Maximum Element in the array : "+Max);

        for(int i=0;i<size;i++)
        {
            if(Arr[i] != Max && Arr[i] > SecondMax)
            {
                SecondMax = Arr[i];
            }
        }

        System.out.println("Second Max element in the array : "+SecondMax);
    }
}