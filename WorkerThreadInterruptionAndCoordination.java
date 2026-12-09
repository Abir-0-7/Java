import java.io.*;
import java.util.*;

class Worker extends Thread
{
    private final int n;
    private final int checkpoint;

    long sum = 0;
    int processed = 0;

    volatile boolean checkpointReached = false;
    boolean interrupted = false;

    Worker(int n, int checkpoint)
    {
        this.n = n;
        this.checkpoint = checkpoint;
    }

    @Override
    public void run()
    {
        // TODO:
        // 1. Process values from 1 to n.
        // 2. Update sum and processed.
        // 3. Use Thread.yield() before the checkpoint.
        // 4. At the checkpoint:
        //      - set checkpointReached to true
        //      - sleep for 60000 milliseconds
        // 5. Handle interruption and terminate the worker.
        for (int i=1;i<=n;i++){
            sum+=i;
            processed++;
            if(i==checkpoint){
                checkpointReached = true;
                try{
                    Thread.sleep(60000);
                    }
                    catch (InterruptedException e)
                    {
                        interrupted = true;
                        return;
                        }
                        }
                        else Thread.yield();
            }
    }
}

class ThreadCoordinator
{
    private final Worker worker;

    ThreadCoordinator(Worker worker)
    {
        this.worker = worker;
    }

    public void execute() throws InterruptedException
    {
        // TODO:
        // 1. Start the worker.
        // 2. Wait for checkpointReached using Thread.yield().
        // 3. Interrupt the worker.
        // 4. Wait for termination using join().
        worker.start();
        while(!worker.checkpointReached){
            Thread.yield();
        }
        worker.interrupt();
        worker.join();
        
        
    }
}

class WorkerThreadInterruptionAndCoordination
{
    public static void main(String[] args)
            throws Exception
    {
        BufferedReader br =
                new BufferedReader(
                        new InputStreamReader(System.in)
                );

        StringTokenizer st =
                new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        Worker worker = new Worker(n, k);

        ThreadCoordinator coordinator =
                new ThreadCoordinator(worker);

        coordinator.execute();

        System.out.println(worker.sum);
        System.out.println(worker.processed);

        if (worker.interrupted)
        {
            System.out.println("INTERRUPTED");
        }
    }
}