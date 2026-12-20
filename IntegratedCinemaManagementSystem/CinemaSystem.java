package IntegratedCinemaManagementSystem;

import CancelledTicketStack.CancellationRecord;
import SeatWaitingQueue.SeatRequest;
import TicketReservationList.Ticket;
import TicketReservationList.TicketList;
import SeatWaitingQueue.SeatQueue;
import CancelledTicketStack.CancellationStack;

public class CinemaSystem {

    TicketList tl;
    SeatQueue sq;
    CancellationStack cs;

    CinemaSystem(TicketList tl, SeatQueue sq, CancellationStack cs) {
        this.tl = tl;
        this.sq = sq;
        this.cs = cs;
    }

    void addTicket(Ticket ticket) {
        tl.addTicket(ticket);
    }

    void addSeatRequest(SeatRequest request) {
        sq.enqueue(request);
    }

    void addCancellationRecord(CancellationRecord record) {
        cs.push(record);
    }

    void printAll() {
        tl.printList();
        System.out.println();
        sq.printQueue();
        System.out.println();
        cs.printStack();
    }


}
