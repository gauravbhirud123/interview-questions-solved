//print numbers from 1 to 5

class Recurssion2
{
    public static void main(String args[])
    {
        int No = 1;
        printNumber(No);
    }

    public static void printNumber(int no)
    {
        if(no == 6)
        {
            return;
        }

        System.out.println(no);
        printNumber(no+1);
    }
}