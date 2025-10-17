import java.util.*;

class Max_Min
{
    public static void main(String arg[])
    {
        Scanner sobj = new Scanner(System.in);
        
        System.out.println("Enter The Size Of Array");
        int size = sobj.nextInt();

        int Arr[] = new int[size];

        System.out.println("Enter Array Element");
        for(int i=0;i<size;i++)
        {
            Arr[i] = sobj.nextInt();
        }

        System.out.println("Array Element is");
        {
            for(int i=0;i<size;i++)
            {
                System.out.print(Arr[i] + " ");
            }
        }

        int Max = Arr[0];

        for(int i=0;i<size;i++)
        {
            if(Arr[i] > Max)
            {
                Max = Arr[i];
            }
        }

        System.out.println("Maximum Number in Array : " + Max);

        int Min = Arr[0];
        
        for(int i=0;i<size;i++)
        {
            if(Arr[i] < Min)
            {
                Min = Arr[i];
            }
        }

        System.out.println("Maximum Number in Array : " + Min);

    }
}