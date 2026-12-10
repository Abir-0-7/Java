import java.util.Scanner;

class GradeTask implements Runnable
{
    private final int marks;

    GradeTask(int marks)
    {
        this.marks = marks;
    }

    @Override
    public void run()
    {
        // TODO:
        // Print "Grade A" if marks are between 80 and 100.
        // Otherwise, print "Other Grade".
        System.out.println(marks>=80 && marks<=100?"Grade A":"Other Grade");
        
    }
}

class MarksheetTask implements Runnable
{
    @Override
    public void run()
    {
        // TODO:
        // Print "Students Marksheet".
        System.out.println("Students Marksheet");
    }
}

public class StudentGradeAndMarksheetUsingMultithreading
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        int marks = scanner.nextInt();

        // TODO:
        // 1. Create a Thread using GradeTask.
        // 2. Create a Thread using MarksheetTask.
        // 3. Start the grade thread.
        // 4. Wait for it to finish using join().
        // 5. Start the marksheet thread.
        // 6. Wait for it to finish using join().
        // 7. Handle InterruptedException properly.
        Thread gradeThread =new Thread(new GradeTask(marks));
        Thread marksheetThread =new Thread(new MarksheetTask());
        try{
            gradeThread.start();
            gradeThread.join();
            marksheetThread.start();
            marksheetThread.join();
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        scanner.close();
    }
}