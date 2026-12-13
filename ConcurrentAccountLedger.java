import java.util.*;

class Account
{
    private long balance;
    private long transactionCount;

    Account(long initialBalance)
    {
        balance = initialBalance;
        transactionCount = 0;
    }

    public synchronized void processTransaction(long amount)
    {
        // TODO: Make this method thread-safe.
        // Update the balance and transaction count.
        balance+=amount;
        transactionCount++;
    }

    public synchronized long getBalance()
    {
        // TODO: Safely return the current balance.
        return balance;
    }

    public synchronized long getTransactionCount()
    {
        // TODO: Safely return the transaction count.
        return transactionCount;
    }
}

// TODO:
// TransactionWorker should extend the Thread Class
class TransactionWorker extends Thread
{
    private final Account account;
    private final long amount;
    private final int repetitions;

    TransactionWorker(
            Account account,
            long amount,
            int repetitions)
    {
        this.account = account;
        this.amount = amount;
        this.repetitions = repetitions;
    }

    @Override
    public void run()
    {
        for (int i = 0; i < repetitions; i++)
        {
            account.processTransaction(amount);

            if (i % 100 == 0)
            {
                Thread.yield();
            }
        }
    }
}

class ConcurrentAccountLedger
{
    public static void main(String[] args)
            throws InterruptedException
    {
        Scanner sc = new Scanner(System.in);

        long initialBalance = sc.nextLong();
        int n = sc.nextInt();

        Account account =
                new Account(initialBalance);

        TransactionWorker[] workers =
                new TransactionWorker[n];

        for (int i = 0; i < n; i++)
        {
            long amount = sc.nextLong();
            int repetitions = sc.nextInt();

            workers[i] =
                    new TransactionWorker(
                            account,
                            amount,
                            repetitions
                    );
        }

        for (TransactionWorker worker : workers)
        {
            worker.start();
        }

        for (TransactionWorker worker : workers)
        {
            worker.join();
        }

        System.out.println(
                "Final Balance: " +
                account.getBalance()
        );

        System.out.println(
                "Transactions Processed: " +
                account.getTransactionCount()
        );

        sc.close();
    }
}