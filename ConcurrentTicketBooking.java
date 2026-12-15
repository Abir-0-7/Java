import java.util.*;

class TicketInventory {
    private int availableTickets;
    private int successfulBookings;

    TicketInventory(int totalTickets) {
        availableTickets = totalTickets;
        successfulBookings = 0;
    }

    // TODO 2: Make this method synchronized.
    // Return false for invalid or unavailable quantities.
    // Otherwise reserve the tickets, count one successful booking, and return true.
    public synchronized boolean bookTickets(int quantity) {
        if(quantity<=0 || quantity>availableTickets)return false;
        else{
            successfulBookings++;
            availableTickets-=quantity;
            return true;
        }
    }

    // TODO 3: Make this method synchronized and return availableTickets.
    public synchronized int getAvailableTickets() {
        return availableTickets;
    }

    // TODO 4: Make this method synchronized and return successfulBookings.
    public synchronized int getSuccessfulBookings() {
        return successfulBookings;
    }
}

// TODO 1: Replace the blank with extends Thread.
class BookingWorker extends Thread
{
    private final TicketInventory inventory;
    private final int quantity;
    private final int attempts;

    BookingWorker(TicketInventory inventory, int quantity, int attempts) {
        this.inventory = inventory;
        this.quantity = quantity;
        this.attempts = attempts;
    }

    @Override
    public void run() {
        for (int i = 0; i < attempts; i++) {
            inventory.bookTickets(quantity);
            if (i % 100 == 0) {
                Thread.yield();
            }
        }
    }
}

class ConcurrentTicketBooking {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int totalTickets = sc.nextInt();
        int n = sc.nextInt();

        TicketInventory inventory = new TicketInventory(totalTickets);
        BookingWorker[] workers = new BookingWorker[n];

        for (int i = 0; i < n; i++) {
            int quantity = sc.nextInt();
            int attempts = sc.nextInt();
            workers[i] = new BookingWorker(inventory, quantity, attempts);
        }

        for (BookingWorker worker : workers) {
            worker.start();
        }
        for (BookingWorker worker : workers) {
            worker.join();
        }

        System.out.println("Tickets Remaining: " + inventory.getAvailableTickets());
        System.out.println("Successful Bookings: " + inventory.getSuccessfulBookings());
        sc.close();
    }
}
