package IntegratedCinemaManagementSystem;

import CancelledTicketStack.CancellationRecord;
import SeatWaitingQueue.SeatRequest;
import TicketReservationList.Ticket;

public class IntegratedSystemDemo {
    public static void main(String[] args) {

        CinemaSystem cinSys = new CinemaSystem();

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

        cinSys.addTicket(t1);
        cinSys.addTicket(t2);
        cinSys.addTicket(t3);
        cinSys.addTicket(t4);
        cinSys.addTicket(t5);
        cinSys.addTicket(t6);
        cinSys.addTicket(t7);
        cinSys.addTicket(t8);
        cinSys.addTicket(t9);
        cinSys.addTicket(t10);

        SeatRequest sr1 = new SeatRequest(1, "Star Wars", 1030L);
        SeatRequest sr2 = new SeatRequest(2, "Interstellar", 1045L);
        SeatRequest sr3 = new SeatRequest(3, "The Batman", 1100L);
        SeatRequest sr4 = new SeatRequest(4, "Inception", 1115L);
        SeatRequest sr5 = new SeatRequest(5, "Training Day", 1130L);

        cinSys.addSeatRequest(sr1);
        cinSys.addSeatRequest(sr2);
        cinSys.addSeatRequest(sr3);
        cinSys.addSeatRequest(sr4);
        cinSys.addSeatRequest(sr5);

        CancellationRecord cr1 = new CancellationRecord(3, "Jonas", 1200L);
        CancellationRecord cr2 = new CancellationRecord(7, "Samuel", 1215L);

        cinSys.addCancellationRecord(cr1);
        cinSys.addCancellationRecord(cr2);

        cinSys.processWaitingCustomer();
        cinSys.processWaitingCustomer();
        cinSys.processWaitingCustomer();
        cinSys.processWaitingCustomer();

        cinSys.printAll();
        System.out.println("\n--- Selection Sort ---");
        cinSys.selectionSort();
    }
}

