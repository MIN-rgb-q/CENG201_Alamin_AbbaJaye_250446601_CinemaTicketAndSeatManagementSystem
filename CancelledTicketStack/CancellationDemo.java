package CancelledTicketStack;

public class CancellationDemo {

    public static void main(String[] args) {
        CancellationStack newStack = new CancellationStack();

        CancellationRecord rec1 = new CancellationRecord(1,"Rachel",1345);
        CancellationRecord rec2 = new CancellationRecord(2,"Zara",1855);
        CancellationRecord rec3 = new CancellationRecord(3,"Laura",1340);
        CancellationRecord rec4 = new CancellationRecord(4,"Samuel",2050);
        CancellationRecord rec5 = new CancellationRecord(5,"David",1530);

        newStack.push(rec1);
        newStack.push(rec2);
        newStack.push(rec3);
        newStack.push(rec4);
        newStack.push(rec5);
        System.out.println("--- Cancellation Stack ---");
        newStack.printStack();

        newStack.pop();
        newStack.pop();
        System.out.println("\n\n------------ After Removal -----------");
        newStack.printStack();
    }

}
