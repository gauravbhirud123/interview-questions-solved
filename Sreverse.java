import java.util.*;
class Sreverse
{
    public static void main(String Args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter String");
        String str = sobj.nextLine();

        /*for(int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            System.out.print(" "+ch);
        }*/

        String reversed = " ";

        for(int i=str.length()-1;i>=0;i--)
        {
            char ch = str.charAt(i);
            reversed = reversed + ch;
            //System.out.print("" +ch);
        }

        System.out.println("Reversed String is : "+reversed);
    }
}