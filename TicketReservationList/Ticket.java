package TicketReservationList;

public class Ticket {

    //instance variable
    int ticketId;
    String customerName;
    String movieName;
    String seatNumber;
    String showTime;
    Ticket next;

    public Ticket(int ticketId,String customerName,String movieName,String seatNumber,String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
        next = null;
    }
}
