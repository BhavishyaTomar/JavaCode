package LinkedList;
class Sll{
    Node head;
    Node tail;
    int size=0;
    void insertAtEnd(int val){
        Node temp = new Node(val);
        if(head == null){
            head = temp;
            tail = temp;
        }
        else{
                tail.next =temp;
                tail = temp;
        }
        size++;
    }
    void insertAtAny(int val, int index){
        if(index==0){
            insertAtBegin(val);
            return;
        }
        if(index==size){
            insertAtEnd(val);
            return;
        }
        if(index>size){
            System.out.println("invalid index");
            return;
        }
        Node temp = new Node(val);
        Node X = head;
        for (int i = 1; i <= index; i++) {
            X = X.next;
        }
        temp.next = X.next;
        X.next = temp;
        size++;
    }

    void display(){
        Node temp = head;
        while(temp!= null) {
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void insertAtBegin(int val){
        Node temp = new Node(val);
        if(head== null){
            head= temp;
            tail= temp;
        }
        else{
            temp.next=head;
            head=temp;
        }
        size++;
    }
    void size(){
        System.out.println("Length of the LL:"+ size);
    }
}
public class Implementation {
    public static void main(String[] args) {
        Sll list = new Sll();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.display();
        list.size();

        list.insertAtBegin(50);
        list.display();
        list.size();

        list.insertAtAny(60,2);
        list.display();
        list.size();

    }
}
