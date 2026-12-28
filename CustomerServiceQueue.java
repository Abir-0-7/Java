import java.util.*;

class Codechef
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();

        Queue<Integer> queue =
            new ArrayDeque<>();

        while (q-- > 0)
        {
            String operation = sc.next();

            switch (operation)
            {
                case "ADD":
                {
                    int x = sc.nextInt();
                    queue.offer(x);

                    // TODO:
                    // Add x to the queue.
                    

                    break;
                }

                case "SERVE":
                {
                    // TODO:
                    // Remove and print the front customer.
                    // Print EMPTY if the queue is empty.
                    if(queue.isEmpty())System.out.println("EMPTY");
                    else System.out.println(queue.poll());
                    break;
                }

                case "FRONT":
                {
                    // TODO:
                    // Print the front customer without removing it.
                    // Print EMPTY if the queue is empty
                    if(queue.isEmpty())System.out.println("EMPTY");
                    else System.out.println(queue.peek());
                    

                    break;
                }

                case "SIZE":
                {
                    // TODO:
                    // Print the queue size.
                    System.out.println(queue.size());
                    break;
                }

                case "EMPTY":
                {
                    // TODO:
                    // Print whether the queue is empty.
                    System.out.println(queue.isEmpty());

                    break;
                }
            }
        }

        sc.close();
    }
}