import java.util.*;
class ArraySum
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        int arr[] = {2, 4, 3, 7, 5, 8, -1};
        int target = 7;

        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]+arr[j] == target)
                {
                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                }
            }
        }
    }
}