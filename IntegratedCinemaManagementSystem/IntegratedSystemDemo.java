package IntegratedCinemaManagementSystem;

import CancelledTicketStack.CancellationRecord;
import SeatWaitingQueue.SeatRequest;
import TicketReservationList.Ticket;
import TicketReservationList.TicketList;
import SeatWaitingQueue.SeatQueue;
import CancelledTicketStack.CancellationStack;

public class IntegratedSystemDemo {
    public static void main(String[] args) {
        TicketList tl = new TicketList();
        SeatQueue sq = new SeatQueue();
        CancellationStack cs = new CancellationStack();

        Ticket t1 = new Ticket(1, "Alex", "Star Wars", "A14", "1530");
        Ticket t2 = new Ticket(2, "Tiana", "The Odyssey", "A12", "1615");
        Ticket t3 = new Ticket(3, "Jonas", "Harry Potter", "C17", "1745");
        Ticket t4 = new Ticket(4, "Quentin", "Training Day", "B02", "1230");
        Ticket t5 = new Ticket(5, "Justin", "Avengers Doomsday", "D05", "1315");
        Ticket t6 = new Ticket(6, "Rachel", "Interstellar", "B11", "2030");
        Ticket t7 = new Ticket(7, "Samuel", "The Dark Knight", "F09", "1045");
        Ticket t8 = new Ticket(8, "Zara", "Inception", "E16", "1900");
        Ticket t9 = new Ticket(9, "David", "Spider-Man", "A08", "1415");
        Ticket t10 = new Ticket(10, "Laura", "The Batman", "C03", "1530");

        tl.addTicket(t1);
        tl.addTicket(t2);
        tl.addTicket(t3);
        tl.addTicket(t4);
        tl.addTicket(t5);
        tl.addTicket(t6);
        tl.addTicket(t7);
        tl.addTicket(t8);
        tl.addTicket(t9);
        tl.addTicket(t10);

        SeatRequest sr1 = new SeatRequest(1, "Star Wars", 1030L);
        SeatRequest sr2 = new SeatRequest(2, "Interstellar", 1045L);
        SeatRequest sr3 = new SeatRequest(3, "The Batman", 1100L);
        SeatRequest sr4 = new SeatRequest(4, "Inception", 1115L);
        SeatRequest sr5 = new SeatRequest(5, "Training Day", 1130L);

        sq.enqueue(sr1);
        sq.enqueue(sr2);
        sq.enqueue(sr3);
        sq.enqueue(sr4);
        sq.enqueue(sr5);

        CancellationRecord cr1 = new CancellationRecord(3, "Jonas", 1200L);
        CancellationRecord cr2 = new CancellationRecord(7, "Samuel", 1215L);

        cs.push(cr1);
        cs.push(cr2);

        CinemaSystem cinSys = new CinemaSystem(tl,sq,cs);

        cinSys.printAll();
        tl.selectionSort();
        System.out.println("\n--- Selection Sort ---");
        tl.printList();
    }
}

