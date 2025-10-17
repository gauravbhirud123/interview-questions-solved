/*#include<stdio.h>
#include<stdbool.h>

bool CheckPallindrome(int iNo)
{
    int iCopy = iNo;  //Xerox kadhali
    int iDigit = 0;
    int iRev = 0;

    while(iNo != 0)
    {
        iDigit = iNo%10;
        iNo = iNo/10;
        iRev = (iRev*10)+iDigit;
    }
    
    return(iRev == iCopy);
    
}

int main()
{
    int iValue = 0;
    int bRet = false;

    printf("Enter number\n");
    scanf("%d",&iValue);

    bRet = CheckPallindrome(iValue);

    if(bRet == true)
    {
        printf("%d is pallindrome number\n",iValue);
    }
    else
    {
        printf("%d is not pallindrome number\n",iValue);
    }

    return 0;

}*/
import java.util.*;
class pallindrome
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Number");
        int No = sobj.nextInt();

        int Copy = No;
        int digit = 0;
        int res = 0;

        while(No != 0)
        {
            digit = No%10;
            res = (res*10)+digit;
            No = No/10;
        }

        if(Copy == res)
        {
            System.out.println("Number is Pallindrome");
        }
        else
        {
            System.out.println("Number is not pallindrome");
        }


    }
}