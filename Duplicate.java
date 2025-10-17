// Remove duplicate from an array
import java.util.*;

class Duplicate
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the size of array");
        int size = sobj.nextInt();

        int Arr[] = new int[size];

        System.out.println("Enter Array Element");
        for(int i=0;i<size;i++)
        {
            Arr[i] = sobj.nextInt();
        }

        Set<Integer> duplicate = new HashSet<>();
        for(int i : Arr)
        {
            duplicate.add(i);
        }

        System.out.println("Array after removing duplicate : ");
        System.out.println(duplicate);

        /*System.out.println("Array after removing duplicates:");
        for (int num : duplicate) 
        {
            System.out.print(num + " ");
        }*/
    }
}