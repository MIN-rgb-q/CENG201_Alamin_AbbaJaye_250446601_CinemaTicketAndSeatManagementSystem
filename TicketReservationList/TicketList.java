package TicketReservationList;

public class TicketList {

    //instance variable
    private Ticket head;

    public TicketList() {
        head = null;
    }

    //adds new ticket reservation to list
    public void addTicket(Ticket t) {

        if (head == null) {
            head = t;
            return;
        }

        if (findTicket(t.ticketId) != null) {
            System.out.println("Duplicate ticket ID found: " + t.ticketId);
            return;
        }

       Ticket temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = t;
    }

    //removes ticket reserved to the list by id
    public void removeTicket(int id) {
        if (head == null) {
            System.out.println("Can't remove from an empty list");
            return;
        }

        if (head.ticketId == id) {
            head = head.next;
            return;
        }

        Ticket temp = head;

        while (temp.next != null && temp.next.ticketId != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            return;
        }

        temp.next = temp.next.next;
    }

    public Ticket findTicket(int id) {
        if (head == null) {
            System.out.println("Can't search an empty list");
            return null;
        }

        Ticket temp = head;

        while (temp != null && temp.ticketId != id) {
            temp = temp.next;
        }

        return temp;
    }

    //display members of the list
    public  void printList() {
        //checks if list is empty
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        //temporary variable
        Ticket temp = head;

        while (temp != null ) {
            System.out.println("Ticket: " + temp.ticketId
                    + "\nCustomer Name: " + temp.customerName
                    + "\nMovie Name: " + temp.movieName
                    + "\nSeat Number: " + temp.seatNumber
                    + "\nShow Time: " + temp.showTime + "\n");
            temp = temp.next;
        }
    }

    public void selectionSort() {
        TicketList sorted = new TicketList();

        while (head != null) {
            Ticket minTicket = head;
            Ticket lastMin = null;

            for (Ticket prev = head; prev.next != null; prev = prev.next) {
                if (Integer.parseInt(prev.next.showTime) < Integer.parseInt(minTicket.showTime)) {
                    minTicket = prev.next;
                    lastMin = prev;
                }
            }

            if (lastMin == null) {
                head = minTicket.next;
            } else {
                lastMin.next = minTicket.next;
            }

            minTicket.next = null;
            sorted.addTicket(minTicket);
        }

        head = sorted.head;
    }

}
