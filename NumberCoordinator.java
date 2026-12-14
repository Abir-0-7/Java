public class NumberCoordinator {

    private boolean oddTurn = true;

    public synchronized void printOdd(int number)
            throws InterruptedException {

        // TODO:
        // Wait until it is the odd thread's turn.
        // Print the number.
        // Give the turn to the even thread.
        // Wake waiting threads.
        while(!oddTurn){ wait();}
        System.out.print(number+" ");
        oddTurn=false;
        notifyAll();

    }

    public synchronized void printEven(int number)
            throws InterruptedException {

        // TODO:
        // Wait until it is the even thread's turn.
        // Print the number.
        // Give the turn to the odd thread.
        // Wake waiting threads.
        while(oddTurn){ wait();}
        System.out.print(number+ " ");
        oddTurn=true;
        notifyAll();

    }
}
