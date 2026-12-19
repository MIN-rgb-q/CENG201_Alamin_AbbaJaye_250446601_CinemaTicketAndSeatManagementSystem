package SeatWaitingQueue;

public class SeatQueue {

    private SeatRequest front;
    private SeatRequest rear;
    private int size;

    public SeatQueue() {
        front = rear = null;
        size = 0;
    }

    public void enqueue(SeatRequest request) {

        SeatRequest newRequest = request;

        if (size == 0) {
            front = newRequest;
            rear = newRequest;
            ++size;
            return;
        }

        rear.next = newRequest;
        rear = newRequest;
    }

    public SeatRequest dequeue() {

        if (size == 0) {return null;}
        SeatRequest removedRequest = front;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        --size;
        return removedRequest;
    }

    public int Size() {
        return size;
    }

    public void Print() {
        if (size == 0) {
            System.out.println("EmptyQueue");
            return;
        }

        SeatRequest temp = front;
        System.out.println("--- Seatinh Queue ---");
        while (temp != null) {
            System.out.println("Movie Name: " + temp.movieName
                    + " \nCustomer Id: " + temp.customerId
                    + "\nRequest Time: " + temp.requestTime + "\n");
            temp = temp.next;
        }
    }
}
