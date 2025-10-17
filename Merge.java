import java.util.*;

class Merge
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the size of array 1");
        int size1 = sobj.nextInt();

        int Arr1 = new int[size1];

        System.out.println("Enter Array Element : ")
        for(int i=0;i<size1;i++)
        {
            Arr1[i] = sobj.nextInt();
        }

        System.out.println("Enter the size of array 2");
        int size2 = sobj.nextInt();

        int Arr2 = new int[size2];

        System.out.println("Enter Array Element : ")
        for(int i=0;i<size2;i++)
        {
            Arr2[i] = sobj.nextInt();
        }

        int Merged[] = new int[size1+size2];

        // Copy elements of Arr1
        for (int i = 0; i < size1; i++) 
        {
            Merged[i] = Arr1[i];
        }

        // Copy elements of Arr2
        for (int i = 0; i < size2; i++) 
        {
            Merged[size1 + i] = Arr2[i];
        }

        // Print merged array
        System.out.println("Merged Array is:");
        for (int i = 0; i < Merged.length; i++) 
        {
            System.out.print(Merged[i] + " ");
        }
    }
   
}