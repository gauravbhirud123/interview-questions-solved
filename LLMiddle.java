public class LLMiddle {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertFirst(121);
        list.insertFirst(111);
        list.insertFirst(101);
        list.insertFirst(51);
        list.insertFirst(21);
        list.insertFirst(11);

        list.display();

        list.middleElement();
        
    }
}

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Insert at the beginning
    public void insertFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    // Display list
    public void display() {
        Node temp = head;
        System.out.print("Contents of Linked List: \n");
        while (temp != null) {
            System.out.print("| " + temp.data + " | -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // Find middle element
    public void middleElement() {
        Node fast = head;  // fast pointer
        Node slow = head;  // slow pointer

        while (fast != null && fast.next != null) {
            fast = fast.next.next; // moves 2 steps
            slow = slow.next;      // moves 1 step
        }

        System.out.println("Middle element is : " + slow.data);
    }
}



/*import java.util.*;
class MiddleLL
{
    public static void main(String args[])
    {
        List<Integer> list = new LinkedList<>();
        list.add(11);
        list.add(21);
        list.add(51);
        list.add(101);
        list.add(111);
        list.add(121);
        list.add(151);

        for(Integer i : list)
        {
            System.out.println(i);
        }

        int slow = 0;
        int fast = 0;

        while(fast < list.size()-1)
        {
            slow = slow + 1;
            fast = fast + 2;
        }
        System.out.println("Middle element : "+ list.get(slow));
    }
}*/
