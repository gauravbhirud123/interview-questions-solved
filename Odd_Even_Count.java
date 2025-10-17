import java.util.*;

class Odd_Even_Count
{
    public static void main(String arg[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Size of Array");
        int Size = sobj.nextInt();

        int Arr[] = new int[Size];

        System.out.println("Enter Array Element");
        for(int i=0;i<Size;i++)
        {
            Arr[i] = sobj.nextInt();
        }


        int EvenCount = 0;
        int OddCount = 0;

        for(int i=0;i<Size;i++)
        {
            if(Arr[i] % 2 == 0)
            {
                EvenCount++;
            }
            else
            {
                OddCount++;
            }
        }

        System.out.println("Even Count Of The Array is : "+EvenCount);
        System.out.println("Odd Count Of The Array is : "+OddCount);

    }
}