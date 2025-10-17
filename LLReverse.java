public class LLReverse{
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertFirst(121);
        list.insertFirst(111);
        list.insertFirst(101);
        list.insertFirst(51);
        list.insertFirst(21);
        list.insertFirst(11);

        list.display();

        list.reverse();

        list.display();
    }
}

class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

class LinkedList {
    Node head;

    // Insert at beginning
    public void insertFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    // Display the list
    public void display() {
        System.out.print("Contents of Linked List: ");
        Node temp = head;
        while (temp != null) {
            System.out.print("| " + temp.data + " | -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // Reverse the list
    public void reverse() {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.next;   // save next
            current.next = prev;   // reverse pointer
            prev = current;        // move prev forward
            current = next;        // move current forward
        }
        head = prev;
    }
}

