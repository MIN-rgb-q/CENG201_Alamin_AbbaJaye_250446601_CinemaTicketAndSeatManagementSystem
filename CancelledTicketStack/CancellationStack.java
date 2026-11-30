package CancelledTicketStack;

public class CancellationStack {

    CancellationRecord top;

    CancellationStack() {
        top = null;
    }

    void push(CancellationRecord record) {
        record.next = top;
        top = record;
    }

    CancellationRecord pop() {
        CancellationRecord removedRecord = top;
        top = top.next;
        return removedRecord;
    }

    CancellationRecord peek() {
        return top;
    }

    void printStack() {
        CancellationRecord temp = top;
        while (temp != null) {
            System.out.printf("\n --- Cancellation Stack ---\n" +
                    " TicketId: %d \n Customer Name: %s \n " +
                    "Cancellation Time: %d",temp.ticketId,temp.customerName,temp.cancellationTime);
            temp = temp.next;
        }
    }

}
