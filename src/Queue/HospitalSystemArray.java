package Queue;

class Queue {
    private int size;
    private String[] arr;
    private int front, rear, count;
    public Queue(int size) {
        this.size = size;
        arr = new String[size];
        front = 0;
        rear = -1;
        count = 0;
    }

    public void enqueue(String patient) {
        if (isFull()) {
            System.out.println("Queue Overflow! Cannot enqueue " + patient);
            return;
        }
        rear = (rear + 1) % size; // circular increment
        arr[rear] = patient;
        count++;
        System.out.println("Enqueued: " + patient);
    }

    public String dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow! Nothing to dequeue.");
            return null;
        }
        String patient = arr[front];
        front = (front + 1) % size; // circular increment
        count--;
        System.out.println("Dequeued: " + patient);
        return patient;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return arr[front];
    }

    public boolean isEmpty() {
        return count == 0;
    }
    public boolean isFull() {
        return count == size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("Queue: ");
        for (int i = 0; i < count; i++) {
            int index = (front + i) % size;
            System.out.print(arr[index] + " ");
        }
        System.out.println();
    }
}
public class HospitalSystemArray {
    public static void main(String[] args) {
        Queue q = new Queue(3);
        q.enqueue("P1");
        q.enqueue("P2");
        q.enqueue("P3");
        q.display();

        q.enqueue("P4");
        q.dequeue();

        System.out.println("Front patient: " + q.peek());

        q.enqueue("P4");
        q.display();

        q.dequeue();
        q.dequeue();
        q.dequeue();
        System.out.println("Is queue empty? " + q.isEmpty());
    }
}
