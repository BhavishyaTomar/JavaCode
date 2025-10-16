package Queue;
class PatientNode {
    String patient;
    PatientNode next;

    PatientNode(String patient) {
        this.patient = patient;
        this.next = null;
    }
}

class PatientQueue {
    private PatientNode front, rear;

    public PatientQueue() {
        front = rear = null;
    }

    public void enqueue(String patient) {
        PatientNode newNode = new PatientNode(patient);
        if (rear == null) { // empty queue
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println("Enqueued: " + patient);
    }

    public String dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow! Nothing to dequeue.");
            return null;
        }
        String patient = front.patient;
        front = front.next;
        if (front == null) { // queue became empty
            rear = null;
        }
        System.out.println("Dequeued: " + patient);
        return patient;
    }

    public String peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        return front.patient;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.print("Queue (front → rear): ");
        PatientNode temp = front;
        while (temp != null) {
            System.out.print(temp.patient + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class HospitalSystemLL {
    public static void main(String[] args) {
        Queue q = new Queue(3);
        q.enqueue("P1");
        q.enqueue("P2");
        q.enqueue("P3");
        q.display();
        String removed = q.dequeue();
        System.out.println("Patient who left: " + removed);

        System.out.println("New front: " + q.peek());

        q.enqueue("P4");
        q.enqueue("P5");
        q.display();

        while (!q.isEmpty()) {
            q.dequeue();
        }
        System.out.println("Is queue empty? " + q.isEmpty());
    }
}
