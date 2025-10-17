//Java program to count the number of words in a string.

import java.util.*;
class Scount
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter String");
        String str = sobj.nextLine();

        int Count = 0;
        String[] words = str.split(" ");
        for(String s : words)
        {
            Count++;
            System.out.println(s);
        }

        System.out.println("Count of words : "+Count);


        /*int count = 1;

        for(int i=0;i<str.length();i++)
        {
            
            if(str.charAt(i) == ' ')
            {
                count++;
            }
        }

        System.out.println("Number Of Words in String : "+count);*/
    }
}