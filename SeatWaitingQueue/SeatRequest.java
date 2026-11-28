package SeatWaitingQueue;

public class SeatRequest {

    int customerId;
    String movieName;
    long requestTime;
    SeatRequest next;

    SeatRequest(int customerId,String movieName,long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
        next = null;
    }
}
