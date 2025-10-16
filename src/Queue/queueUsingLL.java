package Queue;
class Node{
    int data;
    Node next;
    public Node(int data){
        this.data = data;
        this.next = null;
    }
}
public class queueUsingLL {
    public Node head;
    public Node tail;

    public queueUsingLL(){
        this.head =null;
        this.tail = null;
    }

    public boolean isEmpty(){
        return head == null;
    }

    public void add(int data){
        Node newnode = new Node(data);
        if(isEmpty()){
            head = newnode;
            tail = newnode;
        }
        else{
            tail.next = newnode;
            tail= newnode;
        }
    }

    public int delete(){
        if(isEmpty()){
            System.out.println("Cannot delete");
        }
        int delete = head.data;
        head = head.next;

        if(head == null){
            this.tail = null;
        }
        return delete;
    }
    public void display(){
        if(isEmpty()){
            System.out.println("Empty Queue");
            return;
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp = temp.next;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        queueUsingLL Q = new queueUsingLL();
        Q.add(1);
        Q.add(2);
        Q.add(3);
        Q.add(4);
        Q.display();

        Q.delete();
        Q.display();
    }
}
