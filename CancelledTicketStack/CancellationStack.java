package CancelledTicketStack;

public class CancellationStack {

    CancellationRecord top;

   public CancellationStack() {
        top = null;
    }

    public void push(CancellationRecord record) {
        record.next = top;
        top = record;
    }

    public CancellationRecord pop() {
        CancellationRecord removedRecord = top;
        top = top.next;
        return removedRecord;
    }

    CancellationRecord peek() {
        return top;
    }

    public void printStack() {
        CancellationRecord temp = top;
        System.out.println("--- Cancellation Stack ---");
        while (temp != null) {
            System.out.printf("\n TicketId: %d \n Customer Name: %s \n " +
                    "Cancellation Time: %d \n",temp.ticketId,temp.customerName,temp.cancellationTime);
            temp = temp.next;
        }
    }

}
