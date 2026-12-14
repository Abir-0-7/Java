public class CoordinatedOddEvenNumberPrinting {

    public static void main(String[] args)
            throws InterruptedException {

        int n = 10;

        NumberCoordinator coordinator =
                new NumberCoordinator();

        OddThread odd =
                new OddThread(coordinator, n);

        EvenThread even =
                new EvenThread(coordinator, n);

        odd.start();
        even.start();

        odd.join();
        even.join();
    }
}