package SeatWaitingQueue;

public class SeatDemo {

    public static void main(String[] args) {
        SeatRequest sr1 = new SeatRequest(1,"Casino Royale",1340);
        SeatRequest sr2 = new SeatRequest(2,"Superman",1220);
        SeatRequest sr3 = new SeatRequest(3,"Jaws",1530);
        SeatRequest sr4 = new SeatRequest(4,"Clayface",1420);
        SeatRequest sr5 = new SeatRequest(5,"SkyFall",1345);
        SeatRequest sr6 = new SeatRequest(6,"The Batman",1545);
        SeatRequest sr7 = new SeatRequest(7,"Wolf Of Wall Street",1215);
        SeatRequest sr8 = new SeatRequest(8,"Avatar",1515);

        SeatQueue sq = new SeatQueue();
        sq.enqueue(sr1);
        sq.enqueue(sr2);
        sq.enqueue(sr3);
        sq.enqueue(sr4);
        sq.enqueue(sr5);
        sq.enqueue(sr6);
        sq.enqueue(sr7);
        sq.enqueue(sr8);
        System.out.println("--- Seating Queue ---");
        sq.printQueue();

        sq.dequeue();
        sq.dequeue();
        sq.dequeue();
        System.out.println("\n\n------------ After Removal -----------");
        sq.printQueue();
    }
}
