package Queue;
class ArrayQueue{
    int[]queue;
    int rear;
    int size;
    int front;
    int capacity;

    public ArrayQueue(int n){
        this.capacity = n;
        this.queue = new int[n];
        this.size=0;
        this.rear=-1;
        this.front=0;
    }
    public boolean isFull(){
       // System.out.println("Queue is full");
        return size==capacity;
    }
    public boolean isEmpty(){
        //System.out.println("empty stack");
        return size==0;
    }

    //Enqueue
    public void add(int val){
        if(isFull()){
            System.out.println("Queue is full cannot add new value");
            return;
        }
//        rear = (rear+1)%capacity;
//        queue[rear] = val;
        rear++;
        queue[rear]= val;
        size++;


    }
    //Dequeue
    public int remove(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
//        int delete = queue[front];
//        front=(front+1)%capacity;
//        size--;
//        return delete;
        int front = queue[0];
        for (int i = 0; i < rear; i++) {
            queue[i] = queue[i+1];
        }
        return front;
    }
    public void display(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        int count =0;
        int i = front;
        while(count<size){
            System.out.print(queue[i]+" ");
            i=(i+1)%size;
            count++;
        }
        System.out.println();
    }

    void size(){
        System.out.println("Length of the queue:"+ size);
    }
}
public class queueUsingArray {
    public static void main(String[] args) {
        ArrayQueue Q = new ArrayQueue(5);
        Q.add(1);
        Q.add(2);
        Q.add(3);
        Q.add(4);
        Q.display();
        Q.size();

        Q.remove(); // remove item from first
        Q.display();
        Q.size();

    }
}
