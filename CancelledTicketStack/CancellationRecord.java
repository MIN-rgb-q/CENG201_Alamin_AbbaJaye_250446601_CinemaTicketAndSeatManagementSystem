package CancelledTicketStack;

public class CancellationRecord {
    //instance variables
    int ticketId;
    String customerName;
    long cancellationTime;
    CancellationRecord next;
    //Constructor for Cancellation Record
    public CancellationRecord(int ticketId,String customerName,long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
        next = null;
    }
}
