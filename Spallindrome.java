import java.util.*;
class Spallindrome
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter String");
        String str = sobj.nextLine();
        

        String rev = "";

        for(int i=str.length()-1;i>=0;i--)
        {
            char ch = str.charAt(i);
            rev = rev + ch;
        }

        if(str.equals(rev))
        {
            System.out.println("String is pallindrome");
        }
        else
        {
            System.out.println("String is not pallindrome");
        }
    }
}