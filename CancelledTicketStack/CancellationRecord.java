package CancelledTicketStack;

public class CancellationRecord {
    int ticketId;
    String customerName;
    long cancellationTime;
    CancellationRecord next;

    public CancellationRecord(int ticketId,String customerName,long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
        next = null;
    }
}
