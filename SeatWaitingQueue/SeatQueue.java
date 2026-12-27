package SeatWaitingQueue;

public class SeatQueue {
    //instance variables
    private SeatRequest front;
    private SeatRequest rear;
    private int size;
    //constructor for SeatQUeue
    public SeatQueue() {
        front = rear = null;
        size = 0;
    }
    //responsible for adding new Nodes into the queue
    public void enqueue(SeatRequest request) {

        SeatRequest newRequest = request;
        //checks if queue is empty
        if (size == 0) {
            front = newRequest;
            rear = newRequest;
            ++size;
            return;
        }

        ++size;
        rear.next = newRequest;
        rear = newRequest;
    }
    //responsible for removing queue members
    public SeatRequest dequeue() {

        if (size == 0) {return null;}
        SeatRequest removedRequest = front;
        front = front.next;
        removedRequest.next = null;
        //Deletes queue if the member is the last
        if (front == null) {
            rear = null;
        }

        --size;
        return removedRequest;
    }
    //returns size of the queue
    public int size() {
        return size;
    }
    //responsible for printing out the queue
    public void printQueue() {
        if (size == 0) {
            System.out.println("EmptyQueue");
            return;
        }

        SeatRequest temp = front;

        while (temp != null) {
            System.out.println("Movie Name: " + temp.movieName
                    + " \nCustomer Id: " + temp.customerId
                    + "\nRequest Time: " + temp.requestTime + "\n");
            temp = temp.next;
        }
    }
}
