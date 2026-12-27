package IntegratedCinemaManagementSystem;

import CancelledTicketStack.CancellationRecord;
import SeatWaitingQueue.SeatRequest;
import TicketReservationList.Ticket;
import TicketReservationList.TicketList;
import SeatWaitingQueue.SeatQueue;
import CancelledTicketStack.CancellationStack;

public class CinemaSystem {
    //instance variables
    TicketList tl;
    SeatQueue sq;
    CancellationStack cs;
    //cinema system constructor
    CinemaSystem() {
        this.tl = new TicketList();
        this.sq = new SeatQueue();
        this.cs = new CancellationStack();
    }
    //responsible for adding Tickets into the system
    void addTicket(Ticket ticket) {
        tl.addTicket(ticket);
    }
    //responsible for adding seat requests into the system
    void addSeatRequest(SeatRequest request) {
        sq.enqueue(request);
    }
    //responsible for adding Cancellation Records into the system
    void addCancellationRecord(CancellationRecord record) {
        cs.push(record);
    }
    //responsible for processing costumers and removing them from the waiting list
    SeatRequest processWaitingCustomer() {
        return sq.dequeue();
    }
    //Uses all the print statements of the different classes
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
