import java.util.*;

class Search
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

        System.out.println("Enter Element that you want to search");
        int target = sobj.nextInt();

        boolean found = false;

        for(int i=0; i<Size; i++)
        {
            if(Arr[i] == target)
            {
                System.out.println(target + " is found at index : " + i);
                found = true;
                break;
            }
            
        }

        if(!found)
        {
            System.out.println(target + " is not found");
        }
    }
}