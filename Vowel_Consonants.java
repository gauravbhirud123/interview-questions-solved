import java.util.*;
class Vowel_Consonants
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter String");
        String str = sobj.nextLine().toLowerCase();

        int VowelCount = 0;
        int ConsonantCount = 0;

       for(int i=0;i<str.length();i++)                                                                                      
       {
            char ch = str.charAt(i);
            {
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                {
                    VowelCount++;
                }
                else
                {
                    ConsonantCount++;
                }
            }
       }

        System.out.println("Vowel Count is : "+VowelCount+ "Consonant Count is : "+ConsonantCount);
    }
}