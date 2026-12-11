import java.util.*;

class SegmentWorker extends Thread {
    private int[] arr;
    private int start;
    private int end;
    private int sum;

    public SegmentWorker(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
        this.sum = 0;
    }

    @Override
    public void run() {
        for (int i = start; i < end; i++) {
            sum += arr[i];
        }
    }

    public int getSum() {
        return sum;
    }
}

class concurrentProgramming {

    public static void processArrayAndPrintResults(int[] arr) throws InterruptedException {
        // TODO: Create worker threads for three segments: [0,3), [3,6), [6,9)
        SegmentWorker x= new SegmentWorker(arr, 0, 3);
        SegmentWorker y= new SegmentWorker(arr, 3, 6);
        SegmentWorker z= new SegmentWorker(arr, 6, 9);

        // TODO: Start all worker threads
        x.start();
        y.start();
        z.start();
        // TODO: Wait for all threads to complete using join()
        x.join();
        y.join();
        z.join();
        
        // TODO: Get segment sums from workers and calculate total sum
        int cnt= x.getSum();
        int cn= y.getSum();
        int c= z.getSum();
        int s=cnt+cn+c;
        // TODO: Print the output in the required format
        System.out.println("Segment 0 Sum: " +cnt);
        System.out.println("Segment 1 Sum: " +cn);
        System.out.println("Segment 2 Sum: " +c);
        System.out.println("Total Sum: " +s);
        
    }

public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[9];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Execution delegated to the helper function
        processArrayAndPrintResults(arr);

        sc.close();
    }
}