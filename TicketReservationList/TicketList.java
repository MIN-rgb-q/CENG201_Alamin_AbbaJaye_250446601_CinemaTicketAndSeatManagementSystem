package TicketReservationList;

public class TicketList {

    //instance variable
    private Ticket head;

    TicketList() {
        head = null;
    }

    //adds new ticket reservation to list
    public void addTicket(Ticket t) {

        if (head == null) {
            head = t;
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

        Ticket temp = head;

        while (temp.next != null && temp.next.ticketId != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            return;
        }

        if (temp == head) {
            head = head.next;
            return;
        }

        temp.next = temp.next.next;
    }

    public Ticket findTicket(int id) {
        if (head == null) {
            System.out.println("Can't remove from an empty list");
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
        Ticket current = head;

        while (current != null) {
            Ticket minTicket = current;

            Ticket nextTicket = current.next;

            while (nextTicket != null) {
                if (Integer.parseInt(nextTicket.showTime) < Integer.parseInt(minTicket.showTime)) {
                    minTicket = nextTicket;
                }
                nextTicket = nextTicket.next;
            }

            Ticket temp = current;
            current.next = minTicket;
            minTicket.next = temp;

            current = current.next;
        }
    }

    public void insertionSort() {
        if (head == null) {return;}

        Ticket temp = head;

        while (temp != null) {
            Ticket after = temp.next;
            while (after != null &&
                    Integer.parseInt(temp.showTime) > Integer.parseInt(after.showTime)) {
                Ticket cur = temp;
                temp = after;
                after = cur;
            }
            temp = temp.next;
        }
    }

}
