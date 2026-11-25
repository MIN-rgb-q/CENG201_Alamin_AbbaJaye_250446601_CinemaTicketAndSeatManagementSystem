package TicketReservationList;

public class TicketDemo {

    public static void main(String[] args) {
        Ticket T1 = new Ticket(1,"Alex","Star Wars","A14","3:30");
        Ticket T2 = new Ticket(2,"Tiana","The Odyssey","A12","4:15");

        TicketList Tlst = new TicketList();
        Tlst.addTicket(T1);
        Tlst.printList();
        Tlst.addTicket(T2);
        Tlst.printList();
    }
}
