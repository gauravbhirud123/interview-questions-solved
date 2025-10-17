import java.util.*;

class Duplicate1
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        List<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(21);
        list.add(21);
        list.add(51);
        list.add(51);
        list.add(101);
        list.add(111);
        list.add(121);
        list.add(121);

        System.out.print("List Before Duplicate : ");
        for(Integer i : list)
        {
            System.out.print(" " + i);
        }

        System.out.println(" ");

        Set<Integer> duplicate = new HashSet<>();
        for(Integer i : list)
        {
            duplicate.add(i);
        }

        System.out.print("List After Duplicate : ");
        for(int i : duplicate)
        {
            System.out.print(" " +i);
        }
    }
}