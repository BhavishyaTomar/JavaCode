package LinkedList;
public class LibraryManagementDLL {
    public static class Node{
        String val;
        Node prev;
        Node next;
        Node(String val){
            this.val = val;
        }
    }
    public static Node insertBookAtHead(Node head, String x) {
        Node book = new Node(x);
        book.next = head;
        if (head != null) {
            head.prev = book;
        }
        head = book;               // update head reference
        return head;
    }

    public static void insertBookAtEnd(Node head, String x){
        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }
        Node book = new Node(x);
        temp.next = book;
        book.prev = temp;
    }
    public static void insertBookAtMiddle(Node head, String x){
        Node temp = head;
        int len = 0;
        while(temp!=null){
            temp = temp.next;
            len++;
        }
        int mid = len/2 +1;
        temp = head;
        for(int i =1;i<mid-1;i++){
            temp = temp.next;     // now temp at the middle
        }
        Node r = temp.next;       // r == middle+1
        Node book = new Node(x);
        temp.next = book;
        book.prev = temp;
        book.next =r;
        r.prev =book;
    }
    public static void displayForward(Node head){
        Node temp = head;
        while(temp!= null){
            System.out.print(temp.val+"-->");
            temp = temp.next;
        }
        System.out.println();
    }
    public static void displayBackward(Node tail){
        Node temp = tail;
        while(temp!=null){
            System.out.print(temp.val+"-->");
            temp= temp.prev;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a = new Node("maths");
        Node b = new Node("English");
        Node c = new Node("science");
        Node d = new Node("hindi");

        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;

        displayForward(a);
        displayBackward(d);
        a= insertBookAtHead(a,"physics"); // for new head (a) is assign again to insert the val at head node
        displayForward(a);
        insertBookAtEnd(a,"history");
        displayForward(a);
        insertBookAtMiddle(a,"biology");
        displayForward(a);
    }
}
