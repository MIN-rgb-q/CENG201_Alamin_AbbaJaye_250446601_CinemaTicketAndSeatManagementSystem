package CancelledTicketStack;

public class CancellationStack {

    CancellationRecord top;
    //constructor
   public CancellationStack() {
        top = null;
    }
    //responsible for adding Records into the stack
    public void push(CancellationRecord record) {
        record.next = top;
        top = record;
    }
    //responsible for removing Records from the stack and returning them
    public CancellationRecord pop() {
       if (top == null) {return null;}
       CancellationRecord removedRecord = top;
        top = top.next;
        return removedRecord;
    }
    //Checks the current top Node
    public CancellationRecord peek() {
        return top;
    }
    //for printing out
    public void printStack() {
        CancellationRecord temp = top;
        while (temp != null) {
            System.out.printf("\n TicketId: %d \n Customer Name: %s \n " +
                    "Cancellation Time: %d \n",temp.ticketId,temp.customerName,temp.cancellationTime);
            temp = temp.next;
        }
    }

}
