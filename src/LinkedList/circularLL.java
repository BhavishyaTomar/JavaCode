package LinkedList;
public class circularLL {
    Node head;
    Node tail;
    public circularLL(){
        this.head = null;
    }
    public void insertAtBegin(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = tail = newNode;
            newNode.next = head;
        }
        else{
            newNode.next=head;
            tail.next=newNode;
            head = newNode;

        }
    }
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            newNode.next = head; // Point to head
        }
        else {
//            newNode.next=head;
//            tail.next=newNode;
//            head = newNode;
            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.next = head;
        }
    }
    void display(){
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }

    public static void main(String[] args) {
        circularLL newnode = new circularLL();
        newnode.insertAtEnd(10);
        newnode.insertAtEnd(20);
        newnode.insertAtEnd(30);
        newnode.insertAtEnd(40);
        newnode.display();
        newnode.insertAtBegin(50);
        newnode.display();

    }
}
