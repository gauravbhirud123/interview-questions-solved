import java.util.*;

class FirstAndLast
{
    public static void main(String args[])
    {
        Scanner sobj = new Scanner(System.in);

        List<String> fruit = new ArrayList<>;
        fruit.add("Banana");
        fruit.add("Cheery");
        fruit.add("Apple");
        fruit.add("WaterMelon");
        fruit.add("MaskMelon");

        if(!fruit.isEmpty())
        {
            String firstElement = fruit.get(0);
            String lastElement = fruit.get(fruit.size()-1);

            System.out.println("First Element is : "+firstElement);
            System.out.ptintln("Last Element is : "+lastElement);
        }
        else
        {
            System.out.println("List is Empty");
        }
    }
}