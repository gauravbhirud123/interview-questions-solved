//swap two string without using third variable.

import java.util.*;
class Sswap
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter First String");
        String str1 = sobj.nextLine();

        System.out.println("Enter Second String");
        String str2 = sobj.nextLine();

        /*int no1 = no1+no2;
        int no2 = no1-no2;
        int no1 = no1-no2;*/

        System.out.println("Before swapping : str1 = "+str1+", str2 = "+str2);

        //Concate str1 and str2 and store in str1
        str1 = str1+str2;
        //Extract the initial part(original part) from the concatenated string 
        str2 = str1.substring(0,str1.length()-str2.length());
        //Extract the remaining part (origianl str2) from the concatenated string
        str1 = str1.substring(str2.length());

        System.out.println("After swapping : str1 = "+str1+", str2 = "+str2);
    }
}