import java.util.*;

class Codechef
{
    static void traverseUsingForEach(
        Queue<Integer> queue)
    {

        boolean fl=true;
        for (int value : queue)
        {
            // TODO:
            // Traverse the queue using
            // an enhanced for loop.
            if(!fl)System.out.print(" ");
            System.out.print(value);
            fl=false;
        }
        System.out.println();
    }

    static void traverseUsingIterator(Queue<Integer> queue)
    {
        Iterator<Integer> iterator =
            queue.iterator();

        boolean fl=true;
        while (iterator.hasNext())
        {
            // TODO:
            // Traverse using hasNext() and next().
            if(!fl)System.out.print(" ");
            System.out.print(iterator.next());
            fl=false;
        }
         System.out.println();
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Queue<Integer> queue =
            new ArrayDeque<>();

        for (int i = 0; i < n; i++)
        {
            queue.offer(sc.nextInt());
        }

        traverseUsingForEach(queue);
        traverseUsingIterator(queue);

        sc.close();
    }
}