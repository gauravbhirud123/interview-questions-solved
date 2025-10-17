// Common element between two arrays
import java.util.*;

class Common
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the size of array 1");
        int size1 = sobj.nextInt();

        int Arr1[] = new int[size1];

        System.out.println("Enter Array Element");

        for(int i=0;i<size1;i++)
        {
            Arr1[i] = sobj.nextInt();
        }

        System.out.println("Enter the size of array 2");
        int size2 = sobj.nextInt();

        int Arr2[] = new int[size2];

        System.out.println("Enter Array Element");
        
        for(int i=0;i<size2;i++)
        {
            Arr2[i] = sobj.nextInt();
        }

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> commonset = new HashSet<>();

        for(int num : Arr1)
        {
            set1.add(num);
        }

        for(int num : Arr2)
        {
            if(set1.contains(num))
            {
                commonset.add(num);
            }
        }

        System.out.println("Common Element is : "+commonset);


    }
}