package LinkedList;

public class displayRecursive {
    public static void print(Node head){
        Node temp = head;
        while(temp!= null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void printRecursive(Node head){
       if(head == null) return ;
      // printRecursive(head.next); // for reverse the list
       System.out.println(head.data);
       printRecursive(head.next);
    }
    public static void main(String[] args) {
        Node a = new Node(15);
        Node b = new Node(25);
        Node c = new Node(35);
        Node d = new Node(45);

        a.next = b;
        b.next =c;
        c.next =d;

        printRecursive (a);
    }
}
