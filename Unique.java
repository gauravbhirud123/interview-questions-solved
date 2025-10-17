//Display Unique Element From Array.

import java.util.*;

class Unique
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Size of Array");
        int size = sobj.nextInt();

        int Arr[] = new int[size];

        System.out.println("Enter Array Element");
        for(int i=0;i<size;i++)
        {
            Arr[i] = sobj.nextInt();
        }

        Map<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<size;i++)
        {
            int no = Arr[i];
            map.put(no,map.getOrDefault(no,0)+1);  
        }

        for(Map.Entry<Integer,Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " -> Occurs " + entry.getValue() +"times");
        }

        System.out.println("Duplicate Elements In Array");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) 
        {
            if (entry.getValue() > 1) 
            {
                System.out.println(entry.getKey() + " appears " + entry.getValue() + " times");
            }
        }

        System.out.println("Unique Elements In Array");
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) 
        {
            if (entry.getValue() == 1) 
            {
                System.out.println(entry.getKey() + " appears " + entry.getValue() + " times");
            }
        }
    }
}