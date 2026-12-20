package TicketReservationList;

public class TicketDemo {

    public static void main(String[] args) {

        TicketList Tlst = new TicketList();

        Ticket T1 = new Ticket(1,"Alex","Star Wars","A14","1530");
        Ticket T2 = new Ticket(2,"Tiana","The Odyssey","A12","1615");
        Ticket T3 = new Ticket(3,"Jonas","Harry Potter","C17","1745");
        Ticket T4 = new Ticket(4,"Quentin","Training Day","B02","1230");
        Ticket T5 = new Ticket(5,"Justin","Avenger Doomsday","D05","1315");

        Tlst.addTicket(T1);
        Tlst.addTicket(T2);
        Tlst.addTicket(T3);
        Tlst.addTicket(T4);
        Tlst.addTicket(T5);

        System.out.println("\n--- Ticket List ---");
        Tlst.printList();

        Tlst.removeTicket(4);

        System.out.println("\n--- Ticket Search ---");
        Ticket found = Tlst.findTicket(2);
        if (found != null) {
            System.out.println("Ticket Found: " + found.customerName);
        } else {
            System.out.println("Ticket not found");
        }

        System.out.println("\n\n------------ After Removal -----------");
        Tlst.printList();
    }
}
