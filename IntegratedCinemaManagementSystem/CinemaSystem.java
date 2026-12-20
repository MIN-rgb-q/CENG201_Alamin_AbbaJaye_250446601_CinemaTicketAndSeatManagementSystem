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

    CinemaSystem() {
        this.tl = new TicketList();
        this.sq = new SeatQueue();
        this.cs = new CancellationStack();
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

    SeatRequest processWaitingCustomer() {
        return sq.dequeue();
    }

    void printAll() {
        System.out.println("--- Ticket List ---");
        tl.printList();
        System.out.println();
        System.out.println("--- Seating Queue ---");
        sq.printQueue();
        System.out.println();
        System.out.println("--- Cancellation Stack ---");
        cs.printStack();
    }

    void selectionSort() {
        tl.selectionSort();
        tl.printList();
    }

}
