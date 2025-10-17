//Find first non repeating character in a string
import java.util.*;

class Sduplicate
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);
        {
            System.out.println("Enter String");
            String str = sobj.nextLine();

            Map<Character,Integer> map = new HashMap<>();

            for(int i=0;i<str.length();i++)
            {
                char ch = str.charAt(i);
                map.put(ch,map.getOrDefault(ch,0)+1);
            }

            System.out.println(map);

            /*System.out.println("Duplicate characters:");
            for (Map.Entry<Character, Integer> entry : map.entrySet()) 
            {
                if (entry.getValue() > 1) 
                {
                    System.out.println(entry.getKey() + " appears " + entry.getValue() + " times");
                    break;
                }
            }*/

            System.out.println("unique characters:");
            for (Map.Entry<Character, Integer> entry : map.entrySet()) 
            {
                if (entry.getValue() == 1) 
                {
                    System.out.println(entry.getKey() + " appears " + entry.getValue() + " times");
                    break;
                }
            }
        }
    }
}