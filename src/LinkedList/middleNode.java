package LinkedList;
import java.util.Scanner;

public class middleNode {
    public static Node findMiddle(Node head) {
        Node temp = head;
        int len = 0;
        while (temp != null) {
            temp = temp.next;
            len++;
        }
        int mid = len/2+1 ;
        temp = head;
        for (int i = 1; i <=mid-1; i++) {
            temp = temp.next;
        }

        return temp; // return middle node
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Linked list must have at least one node.");
            sc.close();
            return;
        }
        System.out.print("Enter node values: ");
        Node head = new Node(sc.nextInt());
        Node temp = head;
        for (int i = 1; i < n; i++) {
            temp.next = new Node(sc.nextInt());
            temp = temp.next;
        }

        Node middleValue = findMiddle(head);

        System.out.println("Middle node value: " + middleValue.data);
        sc.close();
    }
}
