package SeatWaitingQueue;

public class SeatDemo {

    public static void main(String[] args) {
        SeatRequest sr1 = new SeatRequest(1,"Jallow",1340);
        SeatRequest sr2 = new SeatRequest(2,"Jallow",1220);
        SeatRequest sr3 = new SeatRequest(3,"Pancho",1530);

        SeatQueue sq = new SeatQueue();
        sq.enqueue(sr1);
        sq.enqueue(sr2);
        sq.enqueue(sr3);
        sq.Print();
    }
}
