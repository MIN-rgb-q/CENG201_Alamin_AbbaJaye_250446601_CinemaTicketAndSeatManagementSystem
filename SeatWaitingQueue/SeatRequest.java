package SeatWaitingQueue;

//Responsible for creating nodes
public class SeatRequest {

    int customerId;
    String movieName;
    long requestTime;
    SeatRequest next;

    public SeatRequest(int customerId,String movieName,long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
        next = null;
    }
}
